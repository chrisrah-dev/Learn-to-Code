package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το {@link java.util.InputMismatchException} δημιουργείται όταν η είσοδος
 * δεν ταιριάζει με τον αναμενόμενο τύπο. Για παράδειγμα, αν ζητήσουμε
 */
public class InputExceptionApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;

        System.out.println("Εισάγετε έναν ακέραιο αριθμό");

        if (!sc.hasNextInt()) {
            System.out.println("Σφάλμα: Η είσοδος δεν είναι έγκυρος ακέραιος αριθμός");
            return;
        }

        num = sc.nextInt();

        System.out.println("Ο αριθμός που εισάγατε είναι: " + num);
    }
}
