package gr.aueb.cf.ch6;

/**
 * Traverse an array. Επίσκεψη σε κάθε στοιχείο
 * του πίνακα και εκτύπωση.
 */
public class ArrayTraverse {

    public static void main(String[] args) {
        int[] scores = {10, 20, 30, 40, 50};

        for (int i =0; i < scores.length; i++) {    // i <= scores.length - 1
            System.out.print(scores[i] + " ");
        }

        // Enhanced
        for (int element : scores) {   // Placeholder. Απλά το δηλώσαμε element, οτιδήποτε μπορούμε να γράψουμε π.χ num αρκεί να έχει νόημα
            System.out.print(element + " ");  // Και με αυτή τη for δεν μπορεί να πάει out of bounds αν γράψουμε κάτι λάθος
        }
    }
}
