package gr.aueb.cf.ch7;

/**
 * Διάφορες λειτουργίες με Strings.
 */
public class StrEtc {

    public static void main(String[] args) {

        // Split a string into an array of strings
        String s = "Athens Uni of Eco and Business";
        String[] tokens;

        tokens = s.split(" ");  // Δηλαδή το διαχωριστικό μεταξύ των tokens είναι το κενό
        // tokens = s.spli(" +");   Θα διάβαζε ένα ή περισσότερα κενά

        for(String token : tokens){
            System.out.println(token);
        }

        // Concatenate strings
        String s1 = "Coding";
        String s2 = " Factory";
        String s3 = s1 + s2;
        String s4 = s1.concat(s2);  // ίδιο με το +
        // s1.concat(" ").concat(s2) chaining, προσθέτω πάνω από ένα πράγμα, κενό και s2 εδώ

        // Replace

        String s5 = s.replace(" ", "_");    // Αντικατάσταση, το πρώτο είναι αυτό που αλλάζω, και το δεύτερο είναι με τι.
        String s6 = s5.replaceAll(" +", "_");    // Διαφορά με τη replace είναι ότι μπορεί να πάρει και regular impression.


        // Format
        char row = 'A';
        int col = 12;
        String seat = String.format("%c%d", row, col);  // Αποθηκεύω την εντολή για μελλοντικές χρήσεις, και την καλώ με return seat;

        // Trim
        String s7 = "  Coding Factory   ";
        String s8 = s7.trim();  // Κάνει trim τα κενά, πολύ βοηθητικό γιατί πολλοί users βάζουν καταλάθος κενά

        // To Upper/Lower Case
        String s9 = "Coding Factory";
        String s10 = "Coding Factory";

        // Normalize
        boolean areEqualIgnoringCase = s9.toUpperCase().equals(s10.toUpperCase());  // equalsIgnoreCase
    }
}
