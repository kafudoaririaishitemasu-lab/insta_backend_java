package instagram.Repository;

import instagram.User;

import java.util.ArrayList;
import java.util.List;

public class Repository {
    private List<User> users = new ArrayList<>();

    public User saveUser(User user) {
        users.add(user);
        return user;
    }

    public boolean fetchData(String username, String password) {
        for (User i : users) {
            if (i.getUsername().equals(username) && i.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
    public User findUser(String username) {
        for (User i : users) {
            if (i.getUsername().equals(username)) {
               return i;
            }
        }
        return null;
    }

    public User findRole(User user) {
            if (user.getRole().equals("ADMIN") || user.getRole().equals("admin")) {
                return user;
            }
            else {
                return null;
            }
    }
}
