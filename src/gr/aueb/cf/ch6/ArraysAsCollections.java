package gr.aueb.cf.ch6;

import java.util.Arrays;

/**
 * Βασικές πράξεις σε συλλογές όπως οι πίνακες:
 * - Filtering
 * - Mapping
 * - Reduce
 */
public class ArraysAsCollections {

    public static void main(String[] args) {

    }

    public static int[] filterEven(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int[] arrayToReturn = new int[arr.length];
        int count = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                arrayToReturn[count++] = num;
            }
        }

        return Arrays.copyOf(arrayToReturn, count);  // Βοηθητική κλάση για πίνακες

    }

    public static int[] mapToDouble(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];

        int[] arrayToReturn = new int[arr.length];  // Ίδιο μέγεθος με τον αρχικό

        for (int num : arr) {
            arrayToReturn[num] = arr[num] * 2;
        }

        return arrayToReturn;
    }


    public static int sum(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int sum = 0;

        for (int num : arr) {
            sum = sum + num;
        }

        return sum;
    }

    public static double avg(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        double avg = 0.0;
        avg = sum(arr) / arr.length;
        return avg;

        // Ή απλά return sum(arr) / (double) arr.length;
    }

    public static boolean areAllEven(int[] arr) {  // αν είναι όλοι άρτιοι
        if (arr == null) return false;

        for (int num : arr) {
            if (num % 2 !=0) return  false; // early exit
        }

        return true;
    }

    public static boolean isAnyEven(int[] arr) {
        if (arr == null) return false;

        for (int i = 0; i < arr.length; i++) {    // Υπογραμμισμένο το for επειδή το inteliJ προτείνει την enhanced for.
            if (arr[i] % 2 == 0) return true;
        }

        return false;
    }


}
