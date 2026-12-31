package gr.aueb.cf.ch7;

/**
 * Παλινδρομική (ή καρκινική) λέξη είναι
 * μία λέξη που διαβάζεται το ίδιο και από τα δύο άκρα
 * Για, παράδειγμα, οι λέξεις "Level", "radar" και "madam".
 */
public class Palindrome {

    public static void main(String[] args) {

    }

    public static Boolean isPalindrome(String s) {
        if  (s == null || s.length() == 0) {
            return true;
        }

        for (int i = 0, j = s.length() ; i < j; i++, j--) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;       // Η i ξεκινάει από δεξιά, η j από αριστερά και συγκρίνουν μέχρι να βρουν κάτι διαφορετικό αλλιώς true
            }
        }

        return true;
    }

    public static boolean isPalindrome1(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return reversed.equals(s);

        // ή
        //    return new StringBuilder(s)
        //        .reverse()
        //        .toString()
        //        .equals(s);
    }
}
