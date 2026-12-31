package gr.aueb.cf.ch7;

/**
 * String equals and compare operations.
 * In Java we use .equals() για ισότητα.
 */
public class StrEqualsAndCompare {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String s2 = "Coding Factory";

        System.out.println(s1 == s2);   // ισότητα δεικτών  (true)
        System.out.println(s1.equals(s2));  // ισότητα περιεχόμενου, αυτό μας ενδιαφέρει

        String s3 = new String("Coding Factory");
        System.out.println(s1 == s3);   // false επειδή είναι new String
        System.out.println(s1.equals(s3));  // true

        System.out.println(s1.equalsIgnoreCase(s2));    // true

        // compareTo() method
        if (s1.compareTo(s2) > 0) {     // Ουσιαστικά τη διαφορά τους, αν βγει θετική το πρώτο είναι μεγαλύτερο από το δεύτερο με βάση το ASCII
            System.out.println("s1 > s2");
        } else if (s1.compareTo(s2) < 0) {
            System.out.println("s1 < s2");
        } else  {   // if (s1.compareTo(s2) == 0)
            System.out.println("s1 == s2");
        }
    }
}
