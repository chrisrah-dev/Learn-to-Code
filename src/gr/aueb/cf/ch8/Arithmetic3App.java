package gr.aueb.cf.ch8;

import java.util.Scanner;

public class Arithmetic3App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        if (num2 == 0) {
            System.out.println("Σφάλμα: Δεν μπορεί να γίνει διαίρεση με το μηδέν.");
        } else {
            result = num1 / num2;
            System.out.println("Το αποτέλεσμα είναι: " + result);
        }

    }
}
