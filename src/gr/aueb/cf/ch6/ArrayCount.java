package gr.aueb.cf.ch6;

import java.util.Scanner;

/**
 * Μετράει το πλήθος των εμφανίσεων ενός
 * ακεραίου μέσα σε έναν πίνακα.
 */
public class ArrayCount {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 2, 2, 4, 5, 5, 4, 3, 5, 4, 4};
        int value = 0;
        int count = 0;

        System.out.println("Δώστε μία τιμή");
        value = in.nextInt();
        count = getCount(arr, value);

        if (count == -1) {
            System.out.println("Η τιμή δεν βρέθηκε");
        } else {
            System.out.printf("Η τιμή %d βρέθηκε %d φορές", value, count);
        }

    }

    /**
     * Υπολογίζει το πλήθος των εμφανίσεων ενός στοιχείου
     * σε ένα δοσμένο πίνακα.
     * @param arr       the input array.
     * @param value     the value to count.
     * @return          the count of occurrences of the value in the array,
     *                  or -1 if the array is null
     */
    public static int getCount (int[] arr, int value) {
        if (arr == null) return -1;
        int count = 0;

        for (int element : arr) { // Σημαίνει ότι για κάθε στοιχείο/element στον πίνακα/arr // Ή for (int i = 0; i < array.length; i++)
            if (element == value) {  // για κάθε στοιχείο που ισούται με το value τότε να ανέβει το count κατά 1
                count++;
            }
        }

        return count;

    }
}
