package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει με τη χρήση μεθόδου το
 * παραγοντικό του n! = 1  * 2 * ... * n.
 */
public class Factorial {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner in = new Scanner(System.in);
        int n = 0;
        int result = 0;

        // Data input
        System.out.println("Εισάγετε ένα θετικό ακέραιο");
        n = in.nextInt();

        // Delegation - Call the service

        result = facto(n);

        // Εκτύπωση του αποτελέσματος
        System.out.println("Το παραγοντικό του " + n + " είναι: " + result);

        // Καλεί δηλαδή τη μέθοδο που ονόμασα ως facto για να επιλύσει το πρόβλημα.
        // Έτσι μπορώ να χρησιμοποιήσω γράφοντας Factorial.facto για να βρω άμεσα το παραγοντικό σε άλλα προγράμματα καθώς
        // θα καλεί την λύση από εδώ

    }

    /**
     * Calculates the factorial of n.
     *
     * @param n the number to calculate the factorial for.
     * @return  the factorial of n.
     */

    // Έχοντας γράψει τον κώδικα αν βάλω /** μου βγάζει από μόνο του την παράμετρο και το return για ευκολότερη τεκμηρίωση.

    public static int facto(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

}
