package gr.aueb.cf.ch5;

/**
 * Υπολογίζει το άθροισμα δύο ακεραίων με τη
 * χρήση μεθόδου.
 */
public class AddMethodApp {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = 0;

        sum = add(a, b);    // AddMethodApp.add

        System.out.println("Το άθροισμα είναι: " + sum);

    }

    public static int add(int a, int b) {       // Μέθοδος όπως το psvm, δεν εκτυπώνει στο τέλος αλλά επιστρέφει τη ζητούμενη τιμή.

       /* // Δήλωση και αρχικοποίηση μεταβλητών
        int sum = 0;

        // Process data

        sum = a + b;

        // Επιστροφή του αποτελέσματος
        return sum;
        */
        return a + b;   // Πιο σύντομο από όλο το προηγούμενο

    }
}
