package dao;

import domain.User;
import jakarta.persistence.EntityManager;

public class UserDAO {
    private EntityManager manager;

    public UserDAO(EntityManager manager) {
        this.manager = manager;
    }

    public void create(domain.User user) {
        manager.persist(user);
    }

    public domain.User findById(Long id) {
        try {
            return manager.createNamedQuery("User.findById", User.class)
                    .setParameter("id", id).getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

}
