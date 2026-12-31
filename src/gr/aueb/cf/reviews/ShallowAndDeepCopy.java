package gr.aueb.cf.reviews;

public class ShallowAndDeepCopy {

    public static void main(String[] args) {

    }

    public static int[] deepCopy(int[] arr) {
        int[] destinationArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }
        return destinationArr;
    }

    /**
     * Shallow copy of an array of Strings, but it is safe
     * because Strings are immutable objects.
     *
     * @param arr   the source array
     * @return  the destination array
     */

    public static String[] shallowCopy(String[] arr) {
        String[] destinationArr = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }
        return destinationArr;
    }

    /**
     * Shallow copy of a two-dimensional array of ints.
     *
     * @param arr
     * @return
     */

    public static int[][] shallowCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];
        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = deepCopy(arr[i]);
        }
        return destinationArr;
    }

    public static int[][] deepCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];
        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = new int[arr[i].length];

            for (int j = 0; j < arr[i].length; j++) {
                destinationArr[i][j] = arr[i][j];
            }
        }
        return destinationArr;
    }
}
