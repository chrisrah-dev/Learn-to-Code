package gr.aueb.cf.ch4;

/**
 * Demo of infinite loop.
 */
public class ForeverApp {

    public static void main(String[] args) {
        final int MAX_COUNT = 100;
        int count = 0;

        for (;;) {    // Οταν δεν έχει τις τρεις εντολές βάζω αυτό που σημαίνει ουσιαστικά forever
            System.out.print("Forever");
            count++;
            if (count % 10 == 0) System.out.println();// Όταν δηλαδή το υπόλοιπο της διαίρεσης του count με το 10 είναι 0
            if (count == MAX_COUNT) break;

        }
    }
}
