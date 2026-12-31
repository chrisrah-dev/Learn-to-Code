package gr.aueb.cf.ch6;

/**
 * Υλοποιεί μία λογική Last-In-First-Out (LIFO).
 */
public class StackApp {

    static int[] stack = new int [10];  // Stack = σαν στοίβα από πιάτα, σε μία στοίβα το τελευταίο που βάζεις είναι το πρώτο που παίρνεις.
    static int top = -1;        // Πάνω από τη main γιατί έτσι μπορούν να χρησιμοποιηθούν από όλες τις μεθόδους της κλάσης StackApp

    public static void main(String[] args) {
        int num = 0;

        push(1);
        push(2);
        push(3);
        printStack();
        num = pop();
        System.out.println("Popped: " + num);
        printStack();           // Δύο φορές printstack για να δω το αποτέλεσμα πριν και μετά την αφαίρεση

    }

    public static void push(int num) {
        if (isFull()) {
            System.out.println("Stack is full");  // error
            return;
        }

        top++;
        stack[top] = num;
        // or just stack[++top] = num;
    }

    public static boolean isFull() {
        return top == stack.length - 1;
    }

    public static int pop() {
        int num = stack[top];
        top--;
        return num;
    }

    public static boolean isEmpty() {
        return top == -1;
    }

    public static void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}
