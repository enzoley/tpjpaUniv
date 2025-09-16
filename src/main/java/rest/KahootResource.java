package rest;

import DAO.KahootDAO;
import DAO.UserDAO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import domain.Kahoot;
import domain.QR;
import domain.Quiz;
import domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jpa.EntityManagerHelper;
import org.jboss.resteasy.annotations.jaxrs.PathParam;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

@Path("/kahoot")
public class KahootResource {

    @PersistenceContext
    private EntityManager manager;

    @GET
    @Path("/getKahootViaKId/{kahootId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getKahootById(@PathParam("kahootId") long kahootId) {
        KahootDAO kdao = new KahootDAO(manager);

        ArrayList<Kahoot> kahootsById = (ArrayList<Kahoot>) kdao.findById(kahootId);

        return Response.ok(kahootsById.get(0)).build();
    }

    @GET
    @Path("/getKahootViaUId/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getKahootByUId(@PathParam("userId") long userId) {
        KahootDAO kdao = new KahootDAO(manager);

        ArrayList<Kahoot> kahootsByOwnerId = (ArrayList<Kahoot>) kdao.findByOwnerId(userId);

        return Response.ok(kahootsByOwnerId.get(0)).build();
    }

    @POST
    @Path("/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Response createQuiz(String body) {
        KahootDAO kdao = new KahootDAO(manager);

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(body);

            long ownerId = root.get("ownerId").asLong();

            UserDAO udao = new UserDAO(manager);

            User owner = udao.findById(ownerId);

            List<QR> qrs = new ArrayList<>();
            if (root.has("qrs")) {
                for (JsonNode qrNode : root.get("qrs")) {
                    String question = qrNode.get("question").asText();

                    // Lire la liste de réponses
                    List<String> reponses = new ArrayList<>();
                    if (qrNode.has("answers")) {
                        for (JsonNode repNode : qrNode.get("answers")) {
                            reponses.add(repNode.asText());
                        }
                    }

                    // Lire l'index de la réponse correcte
                    int correctIndex = qrNode.has("correctAnswerIndex") ? qrNode.get("correctAnswerIndex").asInt() : 0;

                    // Créer le QR et l'ajouter à la liste
                    QR qr = new QR();
                    qr.setQuestion(question);
                    qr.setAnswers(reponses);
                    qr.setCorrectAnswerIndex(correctIndex);
                    qrs.add(qr);
                }
            }

            Quiz quiz = new Quiz(owner, qrs);

            manager.persist(quiz);

            return Response.ok(quiz).build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST).entity("Erreur de parsing").build();
        }
    }

}
