package bank;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private final String bankName;
    private int count = 20000;
    private final List<Account> accounts = new ArrayList<>();

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public Account createAccount(String name, int pin) {
        Account account = new Account(name, pin);
        account.setAccountNumber(++count);
        accounts.add(account);

        return account;

    }

    public Account findAccount(int accountNumber) {

        for  (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        throw new IllegalArgumentException("Invalid account number ");
    }

    public int checkBalance(int accountNumber, int pin) {
        Account existingAccount = findAccount(accountNumber);

        return existingAccount.checkBalance(pin);

    }

    public void deposit(int accountNumber , int amount) {
        Account account = findAccount(accountNumber);

        account.deposit(amount);

    }

    public void withdraw(int accountNumber , int pin ,  int amount) {
        Account account = findAccount(accountNumber);

        account.withdraw(pin , amount);

    }

    public void transfer(int myAccountNumber , int pin , int yourAccountNumber, int amount) {
        Account myAccount = findAccount(myAccountNumber);
        Account yourAccount = findAccount(yourAccountNumber);

        myAccount.withdraw(pin , amount);
        yourAccount.deposit(amount);

    }
}
