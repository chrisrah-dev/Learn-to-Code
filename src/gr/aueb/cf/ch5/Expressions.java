package gr.aueb.cf.ch5;

/**
 * Demo για floating point numbers (δεκαδικούς).
 */
public class Expressions {

    public static void main(String[] args) {
        final double PI = 3.141592;
        int myInt = 10;
        float myFloat = 10.5f;  // 10,5 είναι double ενώ το float 32bit οπότε χάνει πληροφορίες οπότε βάζω type suffix f για μετατροπή σε float
        double myDouble = 10.5;
        double result = 0.0;

        result = myInt + myFloat + myDouble;        // Auto-widening

        System.out.println("Result = " + result);
        System.out.printf("Formatted Result = %.2f\n", result); // .2 πόσα δεκαδικά θέλω

        System.out.printf("PI: %.5e\n", PI); // %e για άρρητους αριθμούς
    }
}
