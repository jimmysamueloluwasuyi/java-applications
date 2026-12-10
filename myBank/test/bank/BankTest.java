package bank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankTest {

    @Test
    public void testThatIHaveABank_ICanCreateAccount_AndIHaveAnAccountNumber() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

    }

    @Test
    public void testThatIHaveABank_ICanCreateAccount_AndIHaveAnAccountNumber_ICanFindMyAccount() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

        Account bobby = bank.createAccount("Kelvin Kings" , 2345);
        assertEquals("Kelvin Kings" , bobby.getName());
        assertEquals(20002, bobby.getAccountNumber());

        Account found = bank.findAccount(20001);
        assertEquals(found, bob);

    }

    @Test
    public void testThatIHaveABank_ICanCreateAccount_AndIHaveAnAccountNumber_IFindMyAccount_PassingTheWrongAccountNumber_AnExceptionIsThrown() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

        Account bobby = bank.createAccount("Kelvin Kings" , 2345);
        assertEquals("Kelvin Kings" , bobby.getName());
        assertEquals(20002, bobby.getAccountNumber());

        assertThrows(IllegalArgumentException.class , () -> bank.findAccount(100001));

    }

    @Test
    public void testThatIHaveABank_ICanCreateAccount_ICanCheckBalance() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

        assertEquals(0 , bank.checkBalance(20001 , 1234));

    }


    @Test
    public void testThatIHaveABank_ICanCreateAccount_ICheckBalance_WithWrongAccountNumber_AnExceptionIsThrown() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

        assertThrows(IllegalArgumentException.class , () -> bank.checkBalance(20009 , 1234));

    }

    @Test
    public void testThatIHaveABank_ICanCreateAccount_MyBalanceIsZero_IDeposit500_MyBalanceIs500() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

        assertEquals(0 , bank.checkBalance(20001 , 1234));

        bank.deposit(20001 , 500);
        assertEquals(500, bank.checkBalance(20001 , 1234));

    }

    @Test
    public void testThatIHaveABank_ICanCreateAccount_MyBalanceIsZero_IDeposit500_MyBalanceIs500_IWithdraw200_MyBalanceIs300() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

        assertEquals(0 , bank.checkBalance(20001 , 1234));

        bank.deposit(20001 , 500);
        assertEquals(500, bank.checkBalance(20001 , 1234));

        bank.withdraw(20001 , 1234 , 200);
        assertEquals(300, bank.checkBalance(20001 , 1234));

    }

    @Test
    public void testThatIHaveABank_ICanCreateAccount_MyBalanceIsZero_IDeposit3000_MyBalanceIs3000_ITransfer2500_MyBalanceIs500() {
        Bank bank = new Bank("Jimmy Bank");

        Account bob = bank.createAccount("Martins John" , 1234);
        assertEquals("Martins John" , bob.getName());
        assertEquals(20001, bob.getAccountNumber());

        Account bobby = bank.createAccount("Kelvin Kings" , 2345);
        assertEquals("Kelvin Kings" , bobby.getName());
        assertEquals(20002, bobby.getAccountNumber());

        assertEquals(0 , bank.checkBalance(20001 , 1234));
        assertEquals(0 , bank.checkBalance(20002 , 2345));

        bank.deposit(20001 , 3000);
        assertEquals(3000, bank.checkBalance(20001 , 1234));

        bank.transfer(20001 , 1234 , 20002 , 2500);
        assertEquals(500, bank.checkBalance(20001 , 1234));

        assertEquals(2500, bank.checkBalance(20002 , 2345));
        assertEquals(2500, bobby.checkBalance(2345));

    }

}
