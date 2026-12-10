package bank;

public class Account {

    private String name;
    private int balance;
    private int pin;
    private int accountNumber;

    public Account(String name , int pin) {
        this.name = name;
        this.pin = pin;
    }

    public int checkBalance(int pin) {
        if (pin != this.pin)
            throw new IllegalArgumentException("Invalid pin");

        return balance;
    }

    public void deposit(int amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");

        balance += amount;
    }

    public void withdraw(int pin, int amount) {
        if (this.pin != pin)
            throw new IllegalArgumentException("Invalid pin");
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");
        if (amount > balance)
            throw new IllegalArgumentException("Insufficient funds");

        balance -= amount;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
