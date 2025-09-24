package service;

import dao.UserDao;
import domain.User;

import java.util.List;

public class UserService {

    private final UserDao userDao = new UserDao();

    public User create(User user) {
        userDao.save(user);
        return user;
    }

    public User getById(Long id) {
        return userDao.findOne(id);
    }

    public void deleteById(Long id) {
        userDao.deleteById(id);
    }

    public List<User> getAll() {
        return userDao.findAll();
    }

    public User update(User user) {
        return userDao.update(user);
    }
}