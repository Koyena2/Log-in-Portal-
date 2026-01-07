import java.util.ArrayList;
import java.util.List;

public class AuthService implements Authentication {

    private List<User> users = new ArrayList<>();

    // Stored (valid) users
    public AuthService() {
        users.add(new User("admin", "1234"));
    }

    @Override
    public boolean login(String inputUsername, String inputPassword) {

        // Compare USER INPUT with STORED users
        for (User user : users) {
            if (user.getUsername().equals(inputUsername)
                    && user.checkPassword(inputPassword)) {
                return true;
            }
        }
        return false;
    }
    // Register new user
    public boolean register(String username, String password) {

        // Check if username already exists
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }

        users.add(new User(username, password));
        return true;
    }
}

