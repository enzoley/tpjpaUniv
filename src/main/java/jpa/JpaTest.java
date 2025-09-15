package jpa;
import java.util.ArrayList;
import java.util.List;

import DAO.KahootDAO;
import domain.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
public class JpaTest {
    private EntityManager manager;
    public JpaTest(EntityManager manager) {
        this.manager = manager;
    }
    /**
     * @param args
     */
    public static void main(String[] args) {
        EntityManager manager = EntityManagerHelper.getEntityManager();
        EntityTransaction tx = manager.getTransaction();

        try {
            tx.begin();
            JpaTest test = new JpaTest(manager);
            test.createEmployees();
            tx.commit();

            //test.listEmployees();

            KahootDAO kdao = new KahootDAO(manager);
            List<Kahoot> kahoots = kdao.findAll();
            for (Kahoot k : kahoots) {
                System.out.println("Kahoot : " + k);
            }

            System.out.println("Kahoot numéro 1 : " + kdao.findById(1L));

            System.out.println("Kahoot owner 1 : " + kdao.findByOwnerId(1L));

            System.out.println(".. done");
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        }
    }


    private void createEmployees() {
        int numOfEmployees = manager.createQuery("Select a From User a", User.class).getResultList().size();
        if (numOfEmployees == 0) {
            User user1 = new User("Zoltan Kovacs", TypeU.Formateur, "password");
            User user2 = new User("John Doe", TypeU.Eleve, "password0");
            manager.persist(user1);
            manager.persist(user2);
            List<QR> quiz1qrs = new ArrayList<>();
            QR q1a = new QR("What is the capital of France?", List.of("Berlin", "Madrid", "Paris", "Rome"), 2);
            QR q1b = new QR("What is 2 + 2?", List.of("3", "4", "5", "6"), 1);
            quiz1qrs.add(q1a);
            quiz1qrs.add(q1b);
            Kahoot k1 = new Quiz(user1, quiz1qrs);
            List<Classement> c1 = new ArrayList<>();
            Classement c1a = new Classement(user2, 10);
            Classement c1b = new Classement(user1, 8);
            c1.add(c1a);
            c1.add(c1b);
            Session s1 = new Session(c1, (Quiz) k1);
            manager.persist(q1a);
            manager.persist(q1b);
            manager.persist(k1);
            manager.persist(c1a);
            manager.persist(c1b);
            manager.persist(s1);
        }
    }
    private void listEmployees() {
        List<User> resultList = manager.createQuery("Select a From User a", User.class).getResultList();
        System.out.println("num of employess:" + resultList.size());
        for (User next : resultList) {
            System.out.println("next employee: " + next);
        }
    }
}

