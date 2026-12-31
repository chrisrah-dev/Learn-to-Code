package gr.aueb.cf.ch12;

public class Main {

    public static void main(String[] args) {
        Account account = new Account(1L, "GR12345", "Anna", "Lambrou",
                "01234567", 1000.0);

        try {
            account.deposit(500.0);
            System.out.println("Deposited 500.0. New balance:" + account.getBalance());

            account.withdraw(200.0, "0123456788");
            System.out.println("Withdrew 200.0. New balance:" + account.getBalance());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
