package bank;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    @Test
    public void testThatIHaveAnAccount_MyBalanceIsZero_IDeposit500_MyBalanceIs500() {
        Account myAccount = new Account("Kelvin Bola" ,1234);
        assertEquals(0, myAccount.checkBalance(1234));

        myAccount.deposit(500);
        assertEquals(500, myAccount.checkBalance(1234));
    }

    @Test
    public void testThatIHaveAnAccount_ICheckMyBalanceWithWrongPassword_AnExceptionIsThrown() {
        Account myAccount = new Account("Kelvin Bola", 1234);
        assertThrows(IllegalArgumentException.class, () -> myAccount.checkBalance(3452));
    }

    @Test
    public void testThatIHaveAnAccount_MyBalanceIsZero_IDepositMinus500_AnExceptionIsThrown_MyBalanceIsZero() {
        Account myAccount = new Account("Kelvin Bola" , 1234);
        assertEquals(0, myAccount.checkBalance(1234));

        assertThrows(IllegalArgumentException.class, () -> myAccount.deposit(-500));
        assertEquals(0, myAccount.checkBalance(1234));
    }

    @Test
    public void testThatIHaveAnAccount_MyBalanceIsZero_IDepositZero_AnExceptionIsThrown_MyBalanceIsZero() {
        Account myAccount = new Account("Kelvin Bola" , 1234);
        assertEquals(0, myAccount.checkBalance(1234));

        assertThrows(IllegalArgumentException.class, () -> myAccount.deposit(0));
        assertEquals(0, myAccount.checkBalance(1234));
    }

    @Test
    public void testThatIHaveAnAccount_MyBalanceIsZero_IDeposit2000_MyBalanceIs2000_IWithdraw700_MyBalanceIs1300() {
        Account myAccount = new Account("Kelvin Bola", 1234);
        assertEquals(0, myAccount.checkBalance(1234));

        myAccount.deposit(2000);
        assertEquals(2000, myAccount.checkBalance(1234));

        myAccount.withdraw(1234, 700);
        assertEquals(1300, myAccount.checkBalance(1234));
    }

    @Test
    public void testThatIHaveAnAccount_MyBalanceIsZero_IDeposit2000_MyBalanceIs2000_IWithdrawWithWrongPassword_AnExceptionIsThrown() {
        Account myAccount = new Account("Kelvin Bola" , 1234);
        assertEquals(0, myAccount.checkBalance(1234));

        myAccount.deposit(2000);
        assertEquals(2000, myAccount.checkBalance(1234));

        assertThrows(IllegalArgumentException.class, () -> myAccount.withdraw(1389, 700));
        assertEquals(2000, myAccount.checkBalance(1234));
    }

    @Test
    public void testThatIHaveAnAccount_MyBalanceIsZero_IDeposit2000_MyBalanceIs2000_IWithdrawMinus700_AnExceptionIsThrown_MyBalanceIs2000() {
        Account myAccount = new Account("Kelvin Bola" , 1234);
        assertEquals(0, myAccount.checkBalance(1234));

        myAccount.deposit(2000);
        assertEquals(2000, myAccount.checkBalance(1234));

        assertThrows(IllegalArgumentException.class, () -> myAccount.withdraw(1234, -700));
        assertEquals(2000, myAccount.checkBalance(1234));
    }

    @Test
    public void testThatIHaveAnAccount_MyBalanceIsZero_IDeposit2000_MyBalanceIs2000_IWithdraw7000_AnExceptionIsThrown_MyBalanceIs2000() {
        Account myAccount = new Account("Kelvin Bola" , 1234);
        assertEquals(0, myAccount.checkBalance(1234));

        myAccount.deposit(2000);
        assertEquals(2000, myAccount.checkBalance(1234));

        assertThrows(IllegalArgumentException.class, () -> myAccount.withdraw(1234, 7000));
        assertEquals(2000, myAccount.checkBalance(1234));
    }
}
