package rest;

import DAO.KahootDAO;
import DAO.UserDAO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import domain.Kahoot;
import domain.QR;
import domain.Quiz;
import domain.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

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
            return Response.ok(kahootsById.get(0)).build();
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
            return Response.ok(kahootsByOwnerId.get(0)).build();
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
    public Response createQuiz(String body) {
        EntityManager manager = getManager();
        EntityTransaction tx = manager.getTransaction();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(body);

            long ownerId = root.get("ownerId").asLong();
            UserDAO udao = new UserDAO(manager);
            User owner = udao.findById(ownerId);
            if (owner == null) {
                return Response.status(Response.Status.NOT_FOUND).entity("Owner non trouvé").build();
            }

            List<QR> qrs = new ArrayList<>();
            if (root.has("qrs")) {
                for (JsonNode qrNode : root.get("qrs")) {
                    String question = qrNode.get("question").asText();
                    List<String> reponses = new ArrayList<>();
                    if (qrNode.has("answers")) {
                        for (JsonNode repNode : qrNode.get("answers")) {
                            reponses.add(repNode.asText());
                        }
                    }
                    int correctIndex = qrNode.has("correctAnswerIndex") ? qrNode.get("correctAnswerIndex").asInt() : 0;
                    QR qr = new QR();
                    qr.setQuestion(question);
                    qr.setAnswers(reponses);
                    qr.setCorrectAnswerIndex(correctIndex);
                    qrs.add(qr);
                }
            }

            Quiz quiz = new Quiz(owner, qrs);

            tx.begin();
            manager.persist(quiz);
            tx.commit();

            return Response.ok(quiz).build();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST).entity("Erreur de parsing").build();
        } finally {
            manager.close();
        }
    }
}