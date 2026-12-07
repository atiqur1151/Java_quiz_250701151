import java.util.Scanner;

public class AuthConsole {
    private final AuthService auth;
    private final Scanner scanner;

    public AuthConsole(AuthService auth, Scanner scanner) {
        this.auth = auth;
        this.scanner = scanner;
    }

    public User loginPrompt() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = auth.login(id, password);
        if (user == null) {
            System.out.println("Invalid ID or password!");
            return null;
        }
        return user;
    }

    public void registerPrompt() {
        System.out.println("\n=== REGISTRATION ===");
        System.out.print("Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Password (minimum 8 characters): ");
        String password = scanner.nextLine();

        System.out.print("Confirm Password: ");
        String confirm = scanner.nextLine();

        String error = auth.register(name, id, email, password, confirm);
        if (error != null) {
            System.out.println("Error: " + error);
            return;
        }

        System.out.println("Registration successful! Please login.");
    }
}
