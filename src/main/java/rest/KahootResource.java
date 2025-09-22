package rest;

import dao.KahootDAO;
import dao.UserDAO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import domain.Kahoot;
import domain.QR;
import domain.Quiz;
import domain.User;
import dto.QuizCreateDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mapper.KahootMapper;
import mapper.QuizMapper;

import java.util.ArrayList;
import java.util.List;

@Path("/kahoot")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Kahoot", description = "Gérer les kahoots")
public class KahootResource {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("defaultPU");

    private EntityManager getManager() {
        return emf.createEntityManager();
    }

    @GET
    @Path("/getKahootViaKId/{kahootId}")
    @Operation(
            summary = "Récupérer un Kahoot par son ID",
            description = "Retourne le Kahoot correspondant à l'identifiant fourni",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Kahoot trouvé",
                            content = @Content(schema = @Schema(implementation = Kahoot.class))),
                    @ApiResponse(responseCode = "404", description = "Kahoot non trouvé")
            }
    )
    public Response getKahootById(@PathParam("kahootId") long kahootId) {
        EntityManager manager = getManager();
        try {
            KahootDAO kdao = new KahootDAO(manager);
            List<Kahoot> kahootsById = kdao.findById(kahootId);
            if (kahootsById.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND).entity("Kahoot non trouvé").build();
            }
            return Response.ok(KahootMapper.toDTO(kahootsById.get(0))).build();
        } finally {
            manager.close();
        }
    }

    @GET
    @Path("/getKahootViaUId/{userId}")
    @Operation(
            summary = "Récupérer un Kahoot par l'ID du propriétaire",
            description = "Retourne le premier Kahoot appartenant à l'utilisateur spécifié",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Kahoot trouvé",
                            content = @Content(schema = @Schema(implementation = Kahoot.class))),
                    @ApiResponse(responseCode = "404", description = "Aucun Kahoot trouvé pour cet utilisateur")
            }
    )
    public Response getKahootByUId(@PathParam("userId") long userId) {
        EntityManager manager = getManager();
        try {
            KahootDAO kdao = new KahootDAO(manager);
            List<Kahoot> kahootsByOwnerId = kdao.findByOwnerId(userId);
            if (kahootsByOwnerId.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND).entity("Aucun Kahoot trouvé pour cet utilisateur").build();
            }
            return Response.ok(KahootMapper.toDTO(kahootsByOwnerId.get(0))).build();
        } finally {
            manager.close();
        }
    }

    @POST
    @Path("/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(
            summary = "Créer un nouveau quiz",
            description = "Crée un quiz avec un owner et une liste de questions/réponses",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Quiz créé avec succès",
                            content = @Content(schema = @Schema(implementation = Quiz.class))),
                    @ApiResponse(responseCode = "400", description = "Erreur dans les données fournies")
            }
    )

    public Response createQuiz(QuizCreateDTO dto) {
        EntityManager manager = getManager();
        EntityTransaction tx = manager.getTransaction();

        try {
            UserDAO udao = new UserDAO(manager);
            User owner = udao.findById(Long.parseLong(dto.getOwnerId()));
            if (owner == null) {
                return Response.status(Response.Status.NOT_FOUND).entity("Owner non trouvé").build();
            }

            Quiz quiz = QuizMapper.toEntity(dto, owner);

            tx.begin();
            manager.persist(quiz);
            tx.commit();

            return Response.ok(QuizMapper.toDTO(quiz)).build();

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST).entity("Erreur lors de la création du quiz").build();
        } finally {
            manager.close();
        }
    }
}