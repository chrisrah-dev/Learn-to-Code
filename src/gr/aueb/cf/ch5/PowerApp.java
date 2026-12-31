package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει τη δύναμη του base^power με μέθοδο.
 */
public class PowerApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner in = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 0;

        // Data input
        System.out.println("Εισάγετε το base");
        base = in.nextInt();
        System.out.println("Εισάγετε το power");
        power = in.nextInt();

        // Delegation

        result = power(base, power);

        // Εκτύπωση αποτελεσμάτων
        System.out.printf("Το %d υψωμένο στην %d ισούται με : %d\n", base, power, result);


    }

    /**
     *
     * @param a the base.
     * @param b the power.
     * @return  the result of a^b.
     */

    public static int power(int a, int b) {
        int result = 1;
        int i = 0;

        while (i < b) {
            result *= a;
            i++;
        }
        return result;
    }
}
