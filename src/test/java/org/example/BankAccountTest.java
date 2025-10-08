package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    BankAccount account;

    @BeforeEach
    void setUp() { account = new BankAccount(); }

    @Test
    void testDepositPositive() {
        account.deposit(100);
        assertEquals(100, account.getBalance());
    }

    @Test
    void testDepositZeroOrNegative() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50));
    }

    @Test
    void testWithdrawLessThanBalance() {
        account.deposit(100);
        account.withdraw(50);
        assertEquals(50, account.getBalance());
    }

    @Test
    void testWithdrawMoreThanBalance() {
        account.deposit(100);
        assertThrows(IllegalStateException.class, () -> account.withdraw(150));
    }

    @AfterEach
    void tearDown() { account = null; }

    @BeforeAll
    static void beforeAll() { System.out.println("Starting BankAccount tests"); }

    @AfterAll
    static void afterAll() { System.out.println("Finished BankAccount tests"); }
}

