package gr.aueb.cf.reviews;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Διαβάζει από τον χρήστη ένα αρχείο που περιέχει ακεραίους απο 1 εώς 49 και
 * δημιουργεί όλες τις εξάδες αριθμών για το παιχνίδι του ΛΟΤΤΟ.
 *
 * Κάθε εξάδα περνάει υπό τον έλεγχο μιας σειράς από φίλτρα που ελέγχουν
 * αν η εξάδα συμμορφώνεται με κάποιους κανόνες που έχουν τεθεί από τον χρήστη.
 *
 * Όπως, να μν περιέχει 3 ή περισσότερους ζυγούς αριθμούς,
 * ή 3 η περισσότερους μονούς αριθμούς,
 * ή να μη περιέχει 3 ή περισσότερους συνεχόμενους αριθμούς,
 */
public class LottoApp {

    public static void main(String[] args) {
        final int LOTTO_SIZE = 6;
        final int MAX_NUMBER = 49;
        int[] inputNumbers = new int[MAX_NUMBER];
        int pivot = 0;
        int result[] = new int[LOTTO_SIZE];
        int num = 0;
        int window;

        try (Scanner sc = new Scanner(new File("C/users/rahio/Desktop/New Folder/lotto-in.txt"));
            PrintStream ps = new PrintStream(new File("C/users/rahio/Desktop/New Folder/lotto-out.txt"))){

            while ((num = sc.nextInt()) != -1 && (pivot <= MAX_NUMBER - 1)) {
                inputNumbers[pivot++] = num;

            }

            int[] numbers = Arrays.copyOfRange(inputNumbers, 0, pivot);
            Arrays.sort(numbers);

            window = pivot - LOTTO_SIZE;
            for (int i = 0; i < window; i++) {
                for (int j = i + 1; j < window + 1; j++) {
                    for (int k = j + 1; k < window + 2; k++) {
                        for (int l = k + 1; l < window + 3; l++) {
                            for (int m = l + 1; m < window + 4; m++) {
                                for (int n = m + 1; n < window + 5; n++) {
                                    result[0] = numbers[i];
                                    result[1] = numbers[j];
                                    result[2] = numbers[k];
                                    result[3] = numbers[l];
                                    result[4] = numbers[m];
                                    result[5] = numbers[n];

                                    if (!isevenCounter(result, 3)) {
                                        ps.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2], result[3], result[4], result[5]);
                                    }
                                }
                            }
                        }
                    }

                }
            }



        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }


    }

    public static boolean isevenCounter(int[] arr, int threshold) {
        int evenCounter = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenCounter++;
            }
        }

        return evenCounter >= threshold;
    }
}