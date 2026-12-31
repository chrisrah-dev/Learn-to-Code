package gr.aueb.cf.ch6;

/**
 * Στο binary search ο πίνακας πρέπει να είναι ταξινομημένος.
 */
public class BinarySearch {

    public static void main(String[] args) {

    }

    public static int binarySearch(int[] arr, int value, int low, int high) {

        if (arr == null) return -1;
        if (low < 0 || high > arr.length -1) return -1;
        if (low > high) return -1;


        int mid = (low + high) / 2;

        if (arr[mid] == value) return mid;
        if (arr[mid] > value) return binarySearch(arr, value, low, mid -1);  // Κάνω αναδρομή και αλλάζω τιμή στο high, πάμε δηλαδή στο αριστερά μισό κομμάτι του πίνακα
        else if (arr[mid] < value) return binarySearch(arr, value, mid + 1, high);    // και εδώ πάω στο δεξιά μισό κομμάτι
        // Αυτά σε ταξινομημένο πίνακα και όχι τυχαίο, πχ στον συγκεκριμένο είναι ταξινομημένος σε αύξουσα

        return -1;
    }


}
