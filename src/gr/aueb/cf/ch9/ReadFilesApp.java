package gr.aueb.cf.ch9;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Διαβάζει και επεξεργάζεται τα περιεχόμενα ενός αρχείου κειμένου.
 */
public class ReadFilesApp {

    public static void main(String[] args) {
        try {
            Path path = Path.of("C:/users/rahio/Desktop/New Folder/students.txt");
            String[] lines = Files.readAllLines(path, StandardCharsets.UTF_8).toArray(new String[0]);

            for (String line : lines) {
                String[] tokens = line.split(" +");
                String firstName = tokens[0];
                String lastName = tokens[1];
                System.out.printf("First Name: %s, Last Name %s\n", firstName, lastName);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
