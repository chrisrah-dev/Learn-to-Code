package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει το παραγοντικό του n
 * με αναδρομικό τρόπο.
 */
public class FactorialRecursive {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0;
        int n = 0;

        n = in.nextInt();

        sum = facto(n);

        System.out.println(sum);
    }

    public static int facto(int n) {
        if (n <= 1) return 1;
        return n * facto(n - 1);

        // Ή
        // return (n <= 1) ? 1 : n* facto(n-1);
    }
}
