package gr.aueb.cf.ch9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Demonstrates the usage of java.io package.
 */
public class FileReadersJavaIo {

    public static void main(String[] args) {
        File file = new File("C:/users/rahio/Desktop/New Folder/file.txt");

        try {
            fileReader(file);

        } catch (IOException e) {
            System.out.println("Error opening file");
        }

    }

    public static void fileReader(File file)  throws IOException{
        try (FileReader fr = new FileReader(file, StandardCharsets.UTF_8)) {    // try-with-resources διαβάζει το αρχείο και το κλείνει μετά χωρίς να χρειάζεται να βάζω εντολές fr.close()
            int ord = 0;

            while ((ord = fr.read()) != -1) {
                System.out.println((char) ord);
            }

        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
            throw e;
        }
    }

    public static void bufferedReader(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    public static void scannerReader(File file) {
        try (Scanner scanner = new java.util.Scanner(file, StandardCharsets.UTF_8)) {
            while (scanner.hasNextLine()) {
                String token = scanner.nextLine();
                System.out.println(token);
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
        }
    }
}
