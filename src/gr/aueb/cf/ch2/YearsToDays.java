package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει την ηλικία του σε έτη _έστω ακέραιοσ)
 */

public class YearsToDays {
    public static void main(String[] args) {
        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner in = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEAR = 365;

        // Data input
        System.out.println("Εισάγεται την ηλικία σας σε έτη:");
        inputAgeInYears = in.nextInt(); // Επειδή τον ονόμασα in: Scanner in

        // Process
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        // Εκτύπωση αποτελεσμάτων

        System.out.printf("Ηλικία σε έτη= %d, Ηλικία σε ημέρες= %d\n" , inputAgeInYears, ageInDays);


    }
}
