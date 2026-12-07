public class Validator {
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 8;
    }
}
