package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει το παραγοντικό του n! = 1 * 2 * 3 * .. * n
 * όπου το n είναι ακέραιος και το εισάγει ο χρήστης
 *
 * Για παράδειγμα: 5! = 1 * 2 * 3 * 4 * 5 = 120
 */
public class FactorialApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int result = 1;
        int i = 1;

        // Εισαγωγή δεδομένων
        System.out.println("Εισάγετε τον ακέραιο σας για να υπολογιστεί το παραγοντικό του:");
        n = sc.nextInt();

        // Επεξεργασία δεδομένων
        while (i <= n)  {
            result *= i;
            i++;
        }

        // Εκτύπωση αποτελεσμάτων
        System.out.printf("Το παραγοντικό του ακεραίου σας είναι %d! = %d:" , n,  result);
    }
}
