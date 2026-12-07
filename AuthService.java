import java.util.HashMap;

public class AuthService {
    private final HashMap<String, User> users = UserStorage.load();

    // Returns an error message, or null if registration succeeds.
    public String register(String name, String id, String email, String password, String confirm) {
        if (name.isEmpty() || id.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "Please fill in all fields!";
        } else if (name.contains(",") || id.contains(",") || password.contains(",")) {
            return "Commas are not allowed in name, ID, or password!";
        } else if (users.containsKey(id)) {
            return "ID already exists!";
        } else if (!Validator.isValidEmail(email)) {
            return "Invalid email!";
        } else if (!password.equals(confirm)) {
            return "Passwords do not match!";
        } else if (!Validator.isValidPassword(password)) {
            return "Password too short! (minimum 8 characters)";
        }

        User user = new User(id, password, name, email);
        users.put(id, user);
        UserStorage.save(user);
        return null;
    }

    // Returns the user if the ID and password match; otherwise returns null.
    public User login(String id, String password) {
        User user = users.get(id);
        if (user != null && user.password.equals(password)) {
            return user;
        }
        return null;
    }
}
