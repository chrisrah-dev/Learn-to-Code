package gr.aueb.cf.reviews;

/**
 * Έστω ένας πίνακας ακεραίων που περιέχει ηλικίες ατόμων σε έτη.
 * Και έστω age είναι η ηλικία ενός ατόμου.
 *
 * Γράψτε μία μέθοδο που επιστρέφει την ηλικιακή διαφορά του ατόμου από
 * τη μέγιστη ηλικία του πίνακα.
 *
 */
public class AgeDiff {

    public static void main(String[] args) {

    }

    public static int getAgeDiff(int[] ages, int age) {

        int maxAge = ages[0];
        for (int a : ages) {
            if (a > maxAge) {
                maxAge = a;
            }
        }

        return maxAge - age;
    }
}
