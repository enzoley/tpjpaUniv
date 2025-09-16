package servlet;

import DAO.KahootDAO;
import DAO.UserDAO;
import domain.Kahoot;
import domain.QR;
import domain.Quiz;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jpa.EntityManagerHelper;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

@WebServlet(name = "createkahoot", urlPatterns = {"/CreateKahoot"})
public class CreateKahoot extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html; charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset=\"UTF-8\">");
            out.println("<link rel=\"stylesheet\" href=\"styleMesKahoot.css\">");
            out.println("<title>Création Kahoot</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");
            EntityManager manager = EntityManagerHelper.getEntityManager();
            KahootDAO kdao = new KahootDAO(manager);
            String ownerId = req.getParameter("ownerId");
            String type = req.getParameter("name");

            if ("Quiz".equals(type)) {
                QR qr1 = new QR();
                QR qr2 = new QR();
                QR qr3 = new QR();
                QR qr4 = new QR();
                QR qr5 = new QR();
                for (int i = 1; i <= 5; i++) {
                    String question = req.getParameter("question" + i);
                    String correct = req.getParameter("correct" + i);

                    String[] options = new String[4];
                    for (int j = 1; j <= 4; j++) {
                        options[j - 1] = req.getParameter("q" + i + "opt" + j);
                    }
                    if (i == 1) {
                        qr1.setQuestion(question);
                        qr1.setAnswers(java.util.Arrays.asList(options));
                        qr1.setCorrectAnswerIndex(Integer.parseInt(correct) - 1);
                    } else if (i == 2) {
                        qr2.setQuestion(question);
                        qr2.setAnswers(java.util.Arrays.asList(options));
                        qr2.setCorrectAnswerIndex(Integer.parseInt(correct) - 1);
                    } else if (i == 3) {
                        qr3.setQuestion(question);
                        qr3.setAnswers(java.util.Arrays.asList(options));
                        qr3.setCorrectAnswerIndex(Integer.parseInt(correct) - 1);
                    } else if (i == 4) {
                        qr4.setQuestion(question);
                        qr4.setAnswers(java.util.Arrays.asList(options));
                        qr4.setCorrectAnswerIndex(Integer.parseInt(correct) - 1);
                    } else {
                        qr5.setQuestion(question);
                        qr5.setAnswers(java.util.Arrays.asList(options));
                        qr5.setCorrectAnswerIndex(Integer.parseInt(correct) - 1);
                    }
                }
                ArrayList<QR> qrs = new ArrayList<>();
                qrs.add(qr1);
                qrs.add(qr2);
                qrs.add(qr3);
                qrs.add(qr4);
                qrs.add(qr5);
                UserDAO udao = new UserDAO(manager);
                domain.User owner = udao.findById(Long.parseLong(ownerId));
                if (owner != null) {
                    Quiz quiz = new Quiz(owner, qrs);
                    EntityTransaction tx = manager.getTransaction();
                    tx.begin();
                    kdao.create(quiz);
                    tx.commit();
                    out.println("<p class='success'>Kahoot créé avec succès !</p>");
                } else {
                    out.println("<p class='error'>Propriétaire non trouvé !</p>");
                }
            } else if ("Sondage".equals(type)) {
                ArrayList<String> questions = new ArrayList<>();
                ArrayList<ArrayList<String>> answers = new ArrayList<>();
                for (int i = 1; i <= 5; i++) {
                    ArrayList<String> ansForQ = new ArrayList<>();
                    String question = req.getParameter("question" + i);
                    if (question != null && !question.trim().isEmpty()) {
                        questions.add(question);
                    }
                    int j = 1;
                    while (true) {
                        String answer = req.getParameter("q" + i + "opt" + j);
                        if (answer == null) break;
                        if (!answer.trim().isEmpty()) {
                            ansForQ.add(answer);
                        }
                        j++;
                    }
                    answers.add(ansForQ);
                }
                UserDAO udao = new UserDAO(manager);
                domain.User owner = udao.findById(Long.parseLong(ownerId));
                if (owner != null) {
                    domain.Sondage sondage = new domain.Sondage(owner, questions, answers, new ArrayList<>());
                    EntityTransaction tx = manager.getTransaction();
                    tx.begin();
                    kdao.create(sondage);
                    tx.commit();
                    out.println("<p class='success'>Kahoot créé avec succès !</p>");
                } else {
                    out.println("<p class='error'>Propriétaire non trouvé !</p>");
                }
            }

            out.println("<a href=\"index.html\" class=\"btn\">Retour à l'accueil</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }

    }
}
