import java.util.Scanner;

public class QuizConsole {
    private final Scanner scanner;

    private final String[][] questions = {
        {"What is the file extension of a Java source file?", ".js", ".java", ".class", ".html"},
        {"Which method is the usual starting point of a Java program?", "start()", "run()", "main()", "begin()"},
        {"Which keyword is used to create a class?", "class", "new", "public", "void"},
        {"Which data type stores whole numbers like 25?", "double", "String", "int", "boolean"},
        {"Which symbol ends most Java statements?", ":", ".", ";", ","},
        {"Which keyword creates an object?", "make", "new", "object", "create"},
        {"Which type stores true or false?", "char", "boolean", "int", "String"},
        {"Which command prints text and moves to a new line?", "System.out.print()", "System.in.read()", "System.out.println()", "Scanner.next()"},
        {"Which loop is commonly used when you know how many times to repeat?", "if", "switch", "for", "class"},
        {"Which keyword is used to make a decision?", "if", "package", "import", "return"}
    };

    private final int[] answers = {1, 2, 0, 2, 2, 1, 1, 2, 2, 0};

    public QuizConsole(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start(User user) {
        System.out.println("\nWelcome, " + user.name + "!");

        boolean playing = true;
        while (playing) {
            int score = runSingleAttempt();
            showFinalScore(score);

            while (true) {
                System.out.println("\n1. Try Again");
                System.out.println("2. Logout");
                System.out.print("Choose an option: ");
                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    break;
                } else if (choice.equals("2")) {
                    playing = false;
                    break;
                } else {
                    System.out.println("Please enter 1 or 2.");
                }
            }
        }
    }

    private int runSingleAttempt() {
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n----------------------------------------");
            System.out.println("Question " + (i + 1) + " of " + questions.length);
            System.out.println(questions[i][0]);

            for (int c = 1; c < questions[i].length; c++) {
                System.out.println("  " + c + ") " + questions[i][c]);
            }

            int selected = readChoice();
            if (selected == answers[i]) {
                score++;
                System.out.println("Correct! Well done.");
            } else {
                System.out.println("Not quite. Correct answer: " + questions[i][answers[i] + 1]);
            }
        }

        return score;
    }

    private int readChoice() {
        while (true) {
            System.out.print("Your answer (1-4): ");
            String input = scanner.nextLine().trim();
            if (input.equals("1") || input.equals("2") || input.equals("3") || input.equals("4")) {
                return Integer.parseInt(input) - 1;
            }
            System.out.println("Please choose a valid option between 1 and 4.");
        }
    }

    private void showFinalScore(int score) {
        System.out.println("\n=== Quiz Completed! ===");
        System.out.println("Your score: " + score + " / " + questions.length);

        String encouragement = score >= 8 ? "Excellent work!" :
                score >= 5 ? "Good job! Keep practicing." : "Keep learning and try again!";
        System.out.println(encouragement);
    }
}
