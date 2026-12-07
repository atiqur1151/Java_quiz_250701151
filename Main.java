import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService auth = new AuthService();
        AuthConsole authConsole = new AuthConsole(auth, scanner);
        QuizConsole quizConsole = new QuizConsole(scanner);

        boolean running = true;
        while (running) {
            System.out.println("\n=== BEGINNER JAVA QUIZ ===");
            System.out.println("1. Login");
            System.out.println("2. Create new account");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine().trim();
            switch (option) {
                case "1":
                    User loggedInUser = authConsole.loginPrompt();
                    if (loggedInUser != null) {
                        quizConsole.start(loggedInUser);
                    }
                    break;
                case "2":
                    authConsole.registerPrompt();
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    break;
            }
        }

        scanner.close();
    }
}
