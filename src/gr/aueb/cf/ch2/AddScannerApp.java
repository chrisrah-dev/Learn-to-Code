package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο Χρήστης εισάγει δύο ακεραίους από το πληκτρολόγιο (standard input, stdin)
 * και υπολογίζει το άθροισμα και το εκτυπώνει
 */
public class AddScannerApp {
    public static void main(String[] args) {


        // Δήλωση και αρχικοποιήση μεταβλητών
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        // Input
        System.out.println("Εισάγεται δύο ακεραίους");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        //Process - Επεξεργασία
        sum = num1 + num2;

        System.out.printf("Το άθροισμα των %d και %d είναι %d\n", num1, num2, sum);

    }
}
