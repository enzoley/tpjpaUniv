package dao;

import dao.generic.AbstractJpaDao;
import domain.User;
import jakarta.persistence.EntityManager;

public class UserDao extends AbstractJpaDao<Long, User> {
    public UserDao() {
        setClazz(User.class);
    }
}