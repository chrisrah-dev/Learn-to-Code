package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει ένα ακέραιο και το πρόγραμμα
 * υπολογίζει το γινόμενο 1*2*3...*n.
 */
public class MulApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int mul = 1;
        int i = 1;

        // Data input
        System.out.println("Εισάγεται έναν ακέραιο για να υπολογιστεί το γινόμενο:");
        num = sc.nextInt();

        // Process
        while (i <= num) {
            mul = mul * i;
            i++;
        }

        // Εκτύπωση αποτελέσματος
        System.out.println("Το γινόμενο είναι: " + mul);
        System.out.printf("Το γινόμενο είναι: %,d", mul);
    }
}
