import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Program07 {

    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new FileReader("student_notes.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException exception) {
            System.out.println("An error occurred while reading the file.");
        }
    }
}