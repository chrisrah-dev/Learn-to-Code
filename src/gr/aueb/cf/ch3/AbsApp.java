package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο. Το πρόγραμμα
 * υπολογίζει το απόλυτο του ακεραίου. Το απόλυτο
 * ενός ακεραίου είναι πάντα θετικός.
 *
 * Για παράδειγμα, το απόλυτο του -5 είναι 5, ενώ
 * το απόλυτο του 5 είναι 5.
 */
public class AbsApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int result = 0;

        // Εισαγωγή δεδομένων
        System.out.println("Εισάγετε τον ακέραιο σας για να υπολογιστεί το απόλυτο");
        num = sc.nextInt();

        // Επεξεργασία δεδομένων
        if (num < 0)  {
            result = num * (-1);
            System.out.println("Το αποτέλεσμα είναι: " + result);
        } else {
            result = num;
            System.out.println("Το αποτέλεσμα είναι: " + result);
        }
        // Δεύτερος τρόπος χωρίς το if. result = (num >= 0) ? num : -num;
        // Όπου κατευθείαν μας διαλέγει num ή -num ανάλογα αν είναι θετικό ή αρνητικό.
    }
}
