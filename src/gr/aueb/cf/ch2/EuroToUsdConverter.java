package gr.aueb.cf.ch2;

import java.util.Scanner;

/** Ο χρήστης δίνει ένα ακέραιο ποσό σε ευρώ και
 * το πρόγραμμα το μετατρέπει σε δολάρια ΗΠΑ με
 * βάση μία ισοτιμία. Εστω 1 Ευρώ = 99 USA cents.
 *
 * Για παράδειγμα, αν ο χρήστης δώσει 100 ευρώ, τότε
 * τα συνολικά USA cents είναι 9900 και αυτό αντισοιχεί
 * σε 99 USA Dollars και 0 USA cents.
 */
public class EuroToUsdConverter {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner in = new Scanner(System.in);
        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaCents = 0;
        int usaDollars = 0;
        final int EUROS_TO_USA_CENTS = 99;
        final int CENTS_PER_DOLLAR = 100;

        // Data input
        System.out.println("Εισάγεται το ποσό σας σε ευρώ:");
        inputEuros = in.nextInt();

        // Process
        totalUsaCents = inputEuros * EUROS_TO_USA_CENTS;
        usaDollars = totalUsaCents / CENTS_PER_DOLLAR;
        usaCents = totalUsaCents % CENTS_PER_DOLLAR;

        // Εκτυπώση αποτελεσμάτων
        System.out.printf("Η μετατροπή σας σε δολάρια είναι: %d και σε cents ειναι: %d", usaDollars, usaCents);
    }
}
