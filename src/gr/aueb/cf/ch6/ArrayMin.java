package gr.aueb.cf.ch6;

/**
 * Βρίσκει το ελάχιστο στοιχείο ενός πίνακα.
 */
public class ArrayMin {

    public static void main(String[] args) {
        int[] arr = {12, 2, 3};
        int minPosition = getMinPosition(arr);

        System.out.printf("Το MIN είναι %d στη θέση %d", arr[minPosition], (minPosition + 1));


    }

    public static int getMinPosition(int[] arr) {
        int minPosition = 0;
        int minValue = arr[minPosition];

        for (int i = 1; i < arr.length; i++) { // i = 1 επειδή ξεκινάει το Position από το 0
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }

        return minPosition;  // Αυτό απευθύνεται στο σύστημα, αν απευθυνόταν στον χρήστη θα έγραφα minPosition +1
    }

    public static int getMinPosition2 (int[] arr) {  // Δεύτερος τρόπος
        int minPosition = 0;
        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }

        return minPosition;
    }

    public static int getMaxPosition(int[] arr) {  // Μέγιστο
        int maxPosition = 0;
        int maxValue = arr[maxPosition];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }
        }

        return maxPosition;
    }
}
