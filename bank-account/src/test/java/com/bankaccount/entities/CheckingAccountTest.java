package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CheckingAccountTest {

    private static final float DELTA = 0.01f;

    private CheckingAccount account;

    @BeforeEach
    void setUp() {
        account = new CheckingAccount(1000f, 12f);
    }

    @Test
    void starts_without_overdraft() {
        assertEquals(0f, account.getOverdraft(), DELTA);
    }

    @Test
    void withdrawing_within_the_balance_behaves_like_the_base_account() {
        assertTrue(account.withdraw(400f));

        assertEquals(600f, account.getBalance(), DELTA);
        assertEquals(0f, account.getOverdraft(), DELTA);
        assertEquals(1, account.getNumberOfWithdrawals());
    }

    @Test
    void withdrawing_more_than_the_balance_leaves_the_rest_as_overdraft() {
        assertTrue(account.withdraw(1500f));

        assertEquals(0f, account.getBalance(), DELTA);
        assertEquals(500f, account.getOverdraft(), DELTA);
        assertEquals(1, account.getNumberOfWithdrawals());
    }

    @Test
    void successive_withdrawals_pile_up_the_overdraft() {
        account.withdraw(1500f);
        account.withdraw(200f);

        assertEquals(700f, account.getOverdraft(), DELTA);
        assertEquals(2, account.getNumberOfWithdrawals());
    }

    @Test
    void rejects_withdrawals_that_are_not_positive() {
        assertFalse(account.withdraw(-100f));

        assertEquals(1000f, account.getBalance(), DELTA);
        assertEquals(0f, account.getOverdraft(), DELTA);
    }

    @Test
    void depositing_without_overdraft_adds_to_the_balance() {
        assertTrue(account.deposit(500f));

        assertEquals(1500f, account.getBalance(), DELTA);
        assertEquals(1, account.getNumberOfDeposits());
    }

    @Test
    void depositing_with_overdraft_reduces_it_without_touching_the_balance() {
        account.withdraw(1500f);

        account.deposit(300f);

        assertEquals(200f, account.getOverdraft(), DELTA);
        assertEquals(0f, account.getBalance(), DELTA);
    }

    @Test
    void depositing_more_than_the_overdraft_clears_it_and_the_rest_goes_to_the_balance() {
        account.withdraw(1500f);

        account.deposit(800f);

        assertEquals(0f, account.getOverdraft(), DELTA);
        assertEquals(300f, account.getBalance(), DELTA);
    }

    @Test
    void depositing_exactly_the_overdraft_clears_it() {
        account.withdraw(1500f);

        account.deposit(500f);

        assertEquals(0f, account.getOverdraft(), DELTA);
        assertEquals(0f, account.getBalance(), DELTA);
    }

    @Test
    void every_deposit_counts_even_when_it_goes_to_the_overdraft() {
        account.withdraw(1500f);

        account.deposit(100f);
        account.deposit(100f);

        assertEquals(2, account.getNumberOfDeposits());
    }

    @Test
    void rejects_deposits_that_are_not_positive() {
        assertFalse(account.deposit(0f));

        assertEquals(1000f, account.getBalance(), DELTA);
        assertEquals(0, account.getNumberOfDeposits());
    }

    @Test
    void the_statement_applies_the_interest_of_the_base_account() {
        account.monthlyStatement();

        assertEquals(1010f, account.getBalance(), DELTA);
    }

    @Test
    void printing_also_shows_the_overdraft() {
        account.withdraw(1500f);

        String text = account.print();

        assertTrue(text.contains("Balance:"));
        assertTrue(text.contains("Monthly fee:"));
        assertTrue(text.contains("Transactions: 1"));
        assertTrue(text.contains("Overdraft: 500"));
    }
}
