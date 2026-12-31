package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει το άθροισμα των βαθμών σε
 * κάποια μαθήματα καθώς και το πλήθος των μαθημάτων
 * και το πρόγραμμα υπολογίζει τον μέσο όρο και στη
 * συνέχεια με βάση τον μέσο όρο, δίνει στο χρήστη το
 * ακόλουθο feedback: 9-10 Άριστα, 7-8 Πολύ καλά,
 * 5-6 Καλά, <5 Αποτυχία.
 *
 * Data Rules
 *      Το άθροισμα των βαθμών δεν μπορεί να είναι αρνητικό
 *      Το πλήθος των μαθημάτων πρέπει να είναι μεγαλύτερο του μηδενός
 *
 * Rule (invariant)
 *      Ο μέσος όρος παίρνει τιμές από 0 - 10
 */
public class GradesApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int totalSubjects = 0;
        int result = 0;

        while (true) {
            System.out.println("Εισάγετε το άθροισμα των βαθμών των μαθημάτων σας");
            num = sc.nextInt();
            System.out.println("Εισάγεται και το πλήθος των μαθημάτων(0 για έξοδο)");
            totalSubjects = sc.nextInt();

            if (totalSubjects == 0) {
                System.out.println("Έξοδος από το πρόγραμμα");
                break;
            }

            if (num < 0) {
                System.out.println("Μη έγκυρος αριθμός, προσπαθήστε ξανά");
                continue;
            }

            if (totalSubjects < 0) {
                System.out.println("Μη έγκυρος αριθμός, προσπαθήστε ξανά");
                continue;
            }

            result = num / totalSubjects;

            if (result < 0 || result > 10) {
                System.out.println("Λάθος αποτέλεσμα παρακαλώ προσπαθήστε ξανά");
                continue;
            }

            if (result >= 9 && result <=10) {
                System.out.println("Άριστα!" + result);
            } else if (result >= 7 && result <=8) {
                System.out.println("Πολύ καλά" + result);
            } else if (result >= 5 && result <= 6) {
                System.out.println("Καλά" +result);
            }else
                System.out.println("Αποτυχία" +result);
        }

    }
}
