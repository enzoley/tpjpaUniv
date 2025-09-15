package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import DAO.KahootDAO;
import domain.Kahoot;
import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jpa.EntityManagerHelper;

@WebServlet(name = "kahootinfos", urlPatterns = {"/KahootInfos"})
public class KahootInfos extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");

        // Récupération des paramètres
        String ownerParam = req.getParameter("owner");
        String kahootParam = req.getParameter("kahoot");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<html><body>");

            if (ownerParam == null || ownerParam.isEmpty()) {
                ownerParam = "-1";
            }
            if (kahootParam == null || kahootParam.isEmpty()) {
                kahootParam = "-1";
            }


            try {
                long ownerId = Long.parseLong(ownerParam);
                long kahootId = Long.parseLong(kahootParam);

                EntityManager manager = EntityManagerHelper.getEntityManager();
                KahootDAO kdao = new KahootDAO(manager);

                // Récupération par ID
                List<Kahoot> kahootsById = kdao.findById(kahootId);
                Kahoot k1 = kahootsById.isEmpty() ? null : kahootsById.get(0);

                // Récupération par Owner ID
                List<Kahoot> kahootsByOwner = kdao.findByOwnerId(ownerId);
                Kahoot k2 = kahootsByOwner.isEmpty() ? null : kahootsByOwner.get(0);

                out.println("<h3>Kahoot by Id :</h3>");
                out.println(k1 != null ? k1 : "Aucun kahoot trouvé pour cet ID.");

                out.println("<h3>Kahoot by Owner Id :</h3>");
                out.println(k2 != null ? k2 : "Aucun kahoot trouvé pour cet Owner ID.");

            } catch (NumberFormatException e) {
                out.println("Invalid input. Please enter valid numeric IDs.");
            }
            out.println("</body></html>");
        }
    }
}
