package gr.aueb.cf.ch7;

/**
 * SCP (String Constant Poll) is a special memory area in the heap where
 * string literals are stored.
 */
public class StrSCP {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String s2 = "Coding Factory";
        /*
        Το ότι τα Strings είναι immutable είναι προϋπόθεση για να λειτουργεί η SCP, και μας δίνει
        ασφάλεια να ξέρουμε ότι τα Strings δεν μπορούν να αλλάξουν.
         */
    }
}
