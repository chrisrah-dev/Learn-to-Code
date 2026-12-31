package gr.aueb.cf.ch6;

/**
 * Array Init & Populate
 */
public class ArrayInit {

    public static void main(String[] args) {
        int[] arr1 = new int[5];  // Default values:0
        // Έτσι δηλώνω έναν πίνακα 5 θέσεων
        int [] arr2 = {1, 2, 7, 14, 71, 5, 100}; // Unsized initialization, Άλλος τρόπος να δημιουργηθεί πίνακας και με μήκος 7
        int [] arr3;
        arr3 = new int [] {4, 8, 7, 45, 67}; // Array initializer, Τρίτος τρόπος να κάνω πίνακα, {. . . } Πρώτα δηλώνω και μετά κάνω populate

        arr1[0] = 2;
        arr1[1] = 3;
        arr1[2] = 4;
        arr1[3] = 5;
        arr1[4] = 6;  // 5 θέσεις ξεκινάει από 0 άρα μέχρι 4
        // arr1[5] = 7;  // IndexOutOfBoundsException

        System.out.println("arr1[0]=" + arr1[0]);
        System.out.println("arr1[1]=" + arr1[1]);
        System.out.println("arr1[2]=" + arr1[2]);
        System.out.println("arr1[3]=" + arr1[3]);
        System.out.println("arr1[4]=" + arr1[4]);
        System.out.println("array length=" + arr1.length); // Δίνει το μήκος του πίνακα, δηλαδή πόσες θέσεις, 5
    }
}
