import bank.Account;
import bank.Bank;

import java.util.Scanner;

public class AtmMachine {

    private static void print(String message) {
        System.out.println(message);
    }

    private static void println(String message) {
        System.out.println(message);
    }

    private static int menu() {
        Scanner inputCollector = new Scanner(System.in);

        String menu = """
                ===== WELCOME TO ATM MACHINE =====
                
                1 . CREATE ACCOUNT
                2 . CHECK BALANCE
                3 . DEPOSIT
                4 . WITHDRAW
                5 . TRANSFER
                
                """;

        println(menu);
        print("Choose from the options above :  ");
        int choice = inputCollector.nextInt();

        return choice;

    }

    public static void main(String[] args) {
        Scanner inputCollector = new Scanner(System.in);
        Bank bank = new Bank("Neo Bank");

        boolean isRunning = true;
        while (isRunning) {
            int choice = menu();
            switch (choice) {
                case 1 -> {
                    print("Enter your name: ");
                    String name = inputCollector.next();
                    print("Enter your pin: ");
                    int pin = inputCollector.nextInt();

                    try {
                        Account account = bank.createAccount(name, pin);
                        println("\nYour account has been created \nThis is your account number " + account.getAccountNumber() + "\n\n");
                    }
                    catch (Exception e) {
                        println("Account creation failed");
                    }

                }

                case 2 -> {
                    print("Enter your account number: ");
                    int accountNumber = inputCollector.nextInt();
                    print("Enter your pin: ");
                    int pin = inputCollector.nextInt();

                    try {
                        println("\nYour account balance is " + bank.checkBalance(accountNumber, pin) + "\n\n");
                    }
                    catch (Exception e) {
                        println(e.getMessage());
                    }
                }

                case 3 -> {
                    print("Enter your account number: ");
                    int accountNumber = inputCollector.nextInt();
                    print("Enter amount: ");
                    int amount = inputCollector.nextInt();

                    try {
                        bank.deposit(accountNumber, amount);
                        println("\n" + amount + " deposited successfully\n\n");
                    }
                    catch (Exception e) {
                        println(e.getMessage());
                    }

                }

                case 4 -> {
                    print("Enter your account number: ");
                    int accountNumber = inputCollector.nextInt();
                    print("Enter your pin: ");
                    int pin = inputCollector.nextInt();
                    print("Enter amount: ");
                    int amount = inputCollector.nextInt();

                    try {
                        bank.withdraw(accountNumber, pin, amount);
                        println("\n" + amount + " withdrawn successfully\n\n");
                    }
                    catch (Exception e) {
                        println(e.getMessage());
                    }
                }

                case 5 -> {
                    print("Enter your account number: ");
                    int accountNumber = inputCollector.nextInt();
                    print("Enter your pin: ");
                    int pin = inputCollector.nextInt();
                    print("Enter recipient's account number: ");
                    int recipientAccountNumber = inputCollector.nextInt();
                    print("Enter amount: ");
                    int amount = inputCollector.nextInt();

                    try {
                        bank.transfer(accountNumber, pin, recipientAccountNumber, amount);
                        println("\n" + amount + " transferred successfully\n\n");
                    }
                    catch (Exception e) {
                        println(e.getMessage());
                    }
                }

                case 0 -> {
                    println("Thank you for using our account");
                    isRunning = false;
                }


            }



        }

    }
}
