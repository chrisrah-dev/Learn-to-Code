package gr.aueb.cf.ch7;

/**
 * String Substring operations.
 */
public class StrSubstring {

    public static void main(String[] args) {
        String s1 = "Coding";

        String s2 = s1.substring(0, 3);  // "Cod" (StartIndex, endIndex - 1)
        String s3 = s1.substring(3);    // "ing"  (Ξεκίνα από τη θέση 3 και πάρε όλες τις παραμέτρους μέχρι το τέλος)

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}
