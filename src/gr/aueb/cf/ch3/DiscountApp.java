package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει την τιμή ενός
 * προϊόντος και το ποσοστό έκπτωσης
 * και το πρόγραμμα υπολογίζει την τελική τιμή.
 *
 * Rules:
 *      price >= 0
 *      discount >= 0 && discount <=100
 */
public class DiscountApp {

    public static void main(String[] args) {

        // Data input & validation
        Scanner sc = new Scanner(System.in);
        int price = 0;
        int discount = 0;
        int total = 0;

        // Process

        while (true) {
            System.out.println("Εισάγεται την τιμή του προϊόντος σας (Έξοδος με 0)");
            price = sc.nextInt();

            if (price == 0) {
                System.out.println("Έξοδος από το πρόγραμμα");
                break;
            }

            if (price < 0) {
                System.out.println("Μη έγκυρη τιμή, προσπαθήστε ξανά");
                continue;
            }

            System.out.println("Εισάγεται το ποσοστό έκπτωσης");
            discount = sc.nextInt();

            if (discount < 0 || discount > 100) {
                System.out.println("Μη έγκυρη τιμή έκπτωσης, προσπαθήστε ξανά");
                continue;
            }

            total = price * (100 - discount) / 100;

            System.out.println("Η τιμή σας είναι:" + total);
            break;
        }

    }
}