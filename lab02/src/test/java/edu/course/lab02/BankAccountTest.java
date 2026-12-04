package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    @Test void depositsAndWithdrawsMoney() {
        BankAccount account = new BankAccount(100);
        account.deposit(50);
        account.withdraw(30);
        assertEquals(120, account.getBalance());
    }

    @Test void rejectsNegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(-1));
    }

    @Test void rejectsInvalidDepositAndWithdrawal() {
        BankAccount account = new BankAccount(10);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-1));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(11));
    }
}