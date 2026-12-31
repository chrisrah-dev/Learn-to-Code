package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει το base^power. Ο χρήστης εισάγει
 * το base και το power και το πρόγραμμα υπολογίζει
 * το base^power και εκτυπώνει το αποτέλεσμα.
 */
public class PowerApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση
        Scanner sc = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        // Εισαγωγή δεδομένων
        System.out.println("Εισάγετε έναν αριθμό");
        base = sc.nextInt();
        System.out.println("Εισάγεται την δύναμη του");
        power = sc.nextInt();

        // Επεξεργασία
        while (i <= power)  {
            result *= base;
            i++;
        }

        // Εκτύπωση αποτελεσμάτων
        System.out.printf("Ο σύνολο είναι: %d", result);
    }
}
