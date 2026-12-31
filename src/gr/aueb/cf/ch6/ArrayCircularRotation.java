package gr.aueb.cf.ch6;

public class ArrayCircularRotation {

    public static void main(String[] args) {

    }

    public static int[] shiftRightBy(int[] arr, int offset) {   // Θα μετακινηθούν όλα τα στοιχεία δεξιά κατά offset
        if (arr == null) return new int[0];
        if (offset < 0) return new int[0];

        int[] rotated = new int[arr.length];

        for (int i = 0; i <arr.length; i++) {
            rotated[(i + offset) % arr.length] = arr[i];  // Mod επειδή όταν φτάνει στο length θέλω να πηγαίνει από την αρχή
            // πχ length = 5,   5 % length = 0 όποτε θα πηγαίνει στη θέση 0 πάλι
        }

        return rotated;
    }
}
