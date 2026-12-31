package gr.aueb.cf.ch7;

/**
 * Επιστρέφει την πρώτη θέση εμφάνισης ενός χαρακτήρα
 * ή ενός sub-string μέσα σε ένα άλλο String.
 */
public class StrIndexOf {

    public static void main(String[] args) {
        String s = "Coding Factory";

        int positiononOding = s.indexOf("o");   // Αν έβαζα κάτι που δεν υπάρχει θα έβγαζε -1
        System.out.println("The index of 'o' is: " + positiononOding); //  Ψάχνει δηλαδή σε ποια πρώτη θέση είναι το 'ο'

        int positionofLasto = s.lastIndexOf("o");
        System.out.println("The last index of 'o' is: " + positionofLasto); // Ενώ εδώ ψάχνει την τελευταία θέση του 'ο'

        String filename = "hello.txt";
        String extension = filename.substring(filename.lastIndexOf(".") + 1); // +1 για να πάει από την τελεία και μετά
        // αν ήθελα να μετρήσει και την τελεία δεν θα έβαζα το +1
        System.out.println("The extension is: " + extension);
        String filenameWithoutExtension = filename.substring(0, filename.lastIndexOf("."));

        // charAt
        char ch = s.charAt(0);  // Ενώ αυτό σου λέει ποιος χαρακτήρας είναι στη θέση 0, δηλαδή το αντίστροφο της indexOf
        System.out.println("The first character is: " + ch);
    }
}
