package gr.aueb.cf.ch13;

/**
 * Lazy initialization
 */
public class OnlyOneCodingFactoryLazy {

    public static OnlyOneCodingFactoryLazy instance;  // null γιατί δεν το κάναμε new

    private OnlyOneCodingFactoryLazy() {

    }

    public static OnlyOneCodingFactoryLazy getInstance() {
        if (instance == null) {
            instance = new OnlyOneCodingFactoryLazy();
        }
        return instance;
    }
}
