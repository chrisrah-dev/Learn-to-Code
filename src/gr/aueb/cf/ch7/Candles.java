package gr.aueb.cf.ch7;

/**
 * Δίνεται ένας πίνακας με τα ΄θψη κεριών (π.χ. [3, 2, 1, 3]).
 * Μετρήστε πόσα κεριά έχουν το μέγιστο ύψος.
 *
 * Για, παράδειγμα, είσοδος: [4, 4, 1, 3]
 * Έξοδος: 2 (υπάρχουν δύο κεριά με ύψος 4, το μέγιστο ύψος είναι 4)
 */
public class Candles {

    public static void main(String[] args) {
        int[] candles = {5, 5, 1, 3, 4, 5, 3, 6, 6};
        System.out.println(max(candles));

    }

    public static int max(int[] candles) {
        int count = 0;
        int maxValue = candles[0];

        for (int i = 0; i < candles.length; i++) {
            if (candles[i] > maxValue) {
                maxValue = candles[i];
                count = 1;
            }else if (candles[i] == maxValue) {
                count++;
            }
        }

        return count;
    }
}
