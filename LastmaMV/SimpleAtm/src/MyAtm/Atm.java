package MyAtm;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Atm {


    public static void withdraw(double balance, double amount)
            throws IllegalArgumentException {

        if (amount > balance) {
            throw new IllegalArgumentException("Not enough money in your account.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        balance = balance - amount;

        System.out.println("New balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter your balance: ");
            double balance = input.nextDouble();

            System.out.print("Enter withdrawal amount: ");
            double amount = input.nextDouble();

            withdraw(balance, amount);
        }

        catch (InputMismatchException e) {
            System.out.println("Error: Please type numbers only, not letters.");
        }

        catch (IllegalArgumentException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }

        catch (Exception e) {
            System.out.println("Something unexpected went wrong.");
        }


    }
}
