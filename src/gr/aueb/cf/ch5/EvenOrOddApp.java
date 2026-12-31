package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ορίζει τις μεθόδους isEven και isOdd για
 * τον έλεγχο ενός ακεραίου αν είναι άρτιος
 * ή περιττός.
 */
public class EvenOrOddApp {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean isEven = false;
        boolean isOdd = false;
        int a = 0;

        System.out.println("EVEN OR ODD");
        a = in.nextInt();

        isEven = isEven(a);
        isOdd = isOdd(a);

        System.out.println("Is it even?" + isEven + "is it Odd" + isOdd);

    }

    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    public static boolean isOdd(int a) {
        return !isEven(a);
    }
}
