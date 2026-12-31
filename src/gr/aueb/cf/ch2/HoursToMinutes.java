package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει  έναν ακέραιο που αντισοιχεί
 * σε ώρες (hours). Το πρόγραμμα μετατρέπει σε λεπτά
 * (minutes) και δευτερόλεπτα (seconds) και τα εκτυπώνει.
 */

public class HoursToMinutes {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση
        Scanner in = new Scanner(System.in);
        int inputInHours = 0;
        int hoursToMinutes = 0;
        int hoursToSeconds = 0;
        final int MINUTES_IN_AN_HOUR = 60;
        final int SECONDS_IN_AN_HOUR = 3600;

        // Data input
        System.out.println("Εισάγεται έναν ακέραιο αριθμό που να αντιστοιχεί σε ώρες");
        inputInHours = in.nextInt();

        // Process
        hoursToMinutes = inputInHours * MINUTES_IN_AN_HOUR;
        hoursToSeconds = inputInHours * SECONDS_IN_AN_HOUR;

        // Result
        System.out.printf("Ο ακέραιος σας %d γραμμενος ως λεπτά είναι= %d, και γραμμένος σε δευτερόλεπτα είναι= %d\n",inputInHours, hoursToMinutes, hoursToSeconds);

    }
}
