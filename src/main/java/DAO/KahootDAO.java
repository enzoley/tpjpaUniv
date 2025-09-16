package DAO;

import domain.Kahoot;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

public class KahootDAO {
    private EntityManager manager;

    public KahootDAO(EntityManager manager) {
        this.manager = manager;
    }

    public void create(domain.Kahoot kahoot) {
        manager.persist(kahoot);
    }

    public List<Kahoot> findAll() {
        return manager.createQuery("SELECT k FROM Kahoot k", domain.Kahoot.class).getResultList();
    }

    public List<domain.Kahoot> findById(Long id) {
        return manager.createNamedQuery("Kahoot.findById", domain.Kahoot.class)
                .setParameter("id", id)
                .getResultList();
    }

    public List<domain.Kahoot> findByOwnerId(Long ownerId) {
        CriteriaBuilder builder = manager.getCriteriaBuilder();
        CriteriaQuery<Kahoot> query = builder.createQuery(Kahoot.class);
        Root<Kahoot> kahoot = query.from(Kahoot.class);
        query.select(kahoot).where(builder.equal(kahoot.get("owner").get("id"), ownerId));
        return manager.createQuery(query).getResultList();
    }
}
