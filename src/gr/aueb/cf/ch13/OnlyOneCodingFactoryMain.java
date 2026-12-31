package gr.aueb.cf.ch13;

public class OnlyOneCodingFactoryMain {

    public static void main(String[] args) {

        OnlyOneCodingFactory singletonFactory =
                OnlyOneCodingFactory.getInstance();

        OnlyOneCodingFactory singletonFactory2 =
                OnlyOneCodingFactory.getInstance();

        singletonFactory.sayHello();
        singletonFactory2.sayHello();

        // Εδώ επιστρέφουν τη μεταβλητή instance και την αποθηκεύουν στο obj1 και obj2 μέσω της μεθόδου
        // getInstance
    }

}
