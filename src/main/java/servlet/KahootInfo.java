package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import domain.Kahoot;
import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jpa.EntityManagerHelper;
import DAO.KahootDAO;

@WebServlet(name = "kahootinfo", urlPatterns = {"/KahootInfo"})
public class KahootInfo extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Affiche le formulaire
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset=\"UTF-8\">");
            out.println("<link rel=\"stylesheet\" href=\"styleRecKahoot.css\">");
            out.println("<title>Rechercher un Kahoot</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<FORM Method=\"POST\" Action=\"/KahootInfos\">");
            out.println("Id Owner : <INPUT type=\"text\" size=\"20\" name=\"owner\"><BR>");
            out.println("Id Kahoot : <INPUT type=\"text\" size=\"2\" name=\"kahoot\"><BR>");
            out.println("<INPUT type=\"submit\" value=\"Send\">");
            out.println("</FORM>");
            out.println("</body>");
            out.println("</html>");
            out.flush();
        }
    }
}
