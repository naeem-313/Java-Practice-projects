import java.io.FileWriter;
import java.io.IOException;

public class filehandling { // Fixed class name (capitalized, no lowercase)

    public static void main(String[] args) {
        try (FileWriter f = new FileWriter("C:\\Users\\user\\Desktop\\Naeem.txt")) { // try-with-resources auto-closes
            f.write("I like pizza"); // Fixed: write() not Write(), semicolon added
            System.out.println("Data written successfully."); // Optional: confirm success
        } catch (IOException e) { // Handles FileWriter exceptions
            System.out.println("Error: " + e.getMessage());
        }
    }
}