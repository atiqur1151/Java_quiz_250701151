import java.io.*;
import java.util.HashMap;

public class UserStorage {
    private static final String FILE_NAME = "users.txt";

    public static HashMap<String, User> load() {
        HashMap<String, User> users = new HashMap<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length == 4) {
                    User user = new User(data[0], data[1], data[2], data[3]);
                    users.put(user.id, user);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load saved users.");
        }
        return users;
    }

    public static void save(User user) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            writer.println(user.id + "," + user.password + "," + user.name + "," + user.email);
        } catch (IOException e) {
            System.out.println("Could not save user.");
        }
    }
}
