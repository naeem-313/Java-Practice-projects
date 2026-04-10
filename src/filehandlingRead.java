import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class filehandlingRead {
    public static void main(String[] args) {
        String filepath = "C:\\Users\\user\\Desktop\\Naeem.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line); // Changed to println for new lines
            }
        } catch (java.io.FileNotFoundException e) {
            System.out.println("File not Found");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}