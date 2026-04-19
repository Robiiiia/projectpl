package service;

import dao.UserDAO;
import model.User;
import util.HashUtil;

public class AuthService {

    private UserDAO dao = new UserDAO();

    public AuthService() {
        if (dao.isEmpty()) {
            dao.add(new User("admin", HashUtil.hash("admin"), "ADMIN"));
        }
    }

    public User login(String username, String password) {
        return dao.find(username, HashUtil.hash(password));
    }
}
