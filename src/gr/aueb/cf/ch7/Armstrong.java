package gr.aueb.cf.ch7;

/**
 * Ένας Armstrong αριθμός είναι ένας αριθμός που ισούται με το άθροισμα των ψηφίων του,
 * καθένα από τα οποία υψώνεται στη δύναμη του αριθμού των ψηφίων.
 *
 * Για, παράδειγμα, ο αριθμός 152 είναι ένας Armstrong αριθμός, επειδή:
 * 1^3 + 5^3 + 3^3 = 153
 */
public class Armstrong {

    public static void main(String[] args) {
        int number = 153;
        System.out.println(number + " Is Armstrong:" + isArmstrong(number));

    }

    public static boolean isArmstrong(int number) {
        int numberOfDigits = 0;
        int temp = 0;
        int digit = 0;
        int sum = 0;

        temp = number;
        while (true) {
            numberOfDigits++;
            temp /= 10;
            if (temp == 0) {
                break;
            }
        }

        temp = number;
        while (true) {
            digit = temp % 10;
            sum += (int) Math.pow(digit, numberOfDigits);
            temp /= 10;
            if (temp == 0) {
                break;  // κάνει επανάληψη ώσπου το temp να μηδενίσει, πχ 153, 153 % 10 = 3, βρίσκω 3^3. με το /= 10 παίρνω τα
                // άλλα ψηφία δηλαδή το 15, άρα δεύτερη επανάληψη 15 % 10 = 5, βρίσκει 5^3, κάνει άλλη μια επανάληψη για τον πρώτο αριθμό
                // και όταν μηδενίσει σταματάει
            }
        }

        return sum == number;
    }
}
