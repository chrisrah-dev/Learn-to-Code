package gr.aueb.cf.ch14.bankapp;

public class Account {
    private long id;
    private String iban;
    private String firstname;
    private String lastname;
    private String taxNumber;
    private double balance;

    public Account(long id, String iban, String firstname, String lastname, String taxNumber, double balance) {
        this.id = id;
        this.iban = iban;
        this.firstname = firstname;
        this.lastname = lastname;
        this.taxNumber = taxNumber;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getTaxNumber() {
        return taxNumber;
    }

    public void setTaxNumber(String taxNumber) {
        this.taxNumber = taxNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Public API = Contract

    public void deposit(double amount) throws Exception {
        try {
            if (amount <= 0) {
                throw new Exception("The amount must be positive.");
            }
            balance += amount;
        } catch (Exception e) {
            System.err.printf("Negative amount=%f is not allowed. %s", amount, e.getMessage());
            throw e;
        }
    }

    public void withdraw(double amount, String taxNumber) throws Exception {
        try {
            if (amount <= 0) {
                throw new Exception("The amount must be positive.");
            }
            if (!this.taxNumber.equals(taxNumber)) {
                throw new Exception("The tax number does not match the tax number.");
            }
            if (balance < amount) {
                throw new Exception("Not enough balance.");
            }
            balance -= amount;
        } catch (Exception e) {
            System.err.printf("Withdrawal amount=%f failed. %s\n", amount, e.getMessage());
            throw e;
        }
    }

    public double getAccountBalance() {
        return balance;
    }
}
