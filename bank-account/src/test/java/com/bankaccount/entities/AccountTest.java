package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class AccountTest {

    private static final float DELTA = 0.01f;

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account(1000f, 12f);
    }

    @Test
    void starts_with_the_balance_and_rate_from_the_constructor() {
        assertEquals(1000f, account.getBalance(), DELTA);
        assertEquals(12f, account.getAnnualRate(), DELTA);
    }

    @Test
    void starts_without_movements_or_fee() {
        assertEquals(0, account.getNumberOfDeposits());
        assertEquals(0, account.getNumberOfWithdrawals());
        assertEquals(0f, account.getMonthlyFee(), DELTA);
    }

    @Test
    void depositing_adds_to_the_balance_and_counts_the_operation() {
        assertTrue(account.deposit(500f));

        assertEquals(1500f, account.getBalance(), DELTA);
        assertEquals(1, account.getNumberOfDeposits());
    }

    @ParameterizedTest
    @ValueSource(floats = {0f, -100f})
    void rejects_deposits_that_are_not_positive(float amount) {
        assertFalse(account.deposit(amount));

        assertEquals(1000f, account.getBalance(), DELTA);
        assertEquals(0, account.getNumberOfDeposits());
    }

    @Test
    void withdrawing_subtracts_from_the_balance_and_counts_the_operation() {
        assertTrue(account.withdraw(400f));

        assertEquals(600f, account.getBalance(), DELTA);
        assertEquals(1, account.getNumberOfWithdrawals());
    }

    @Test
    void does_not_allow_withdrawing_more_than_the_balance() {
        assertFalse(account.withdraw(1500f));

        assertEquals(1000f, account.getBalance(), DELTA);
        assertEquals(0, account.getNumberOfWithdrawals());
    }

    @Test
    void allows_withdrawing_the_whole_balance() {
        assertTrue(account.withdraw(1000f));

        assertEquals(0f, account.getBalance(), DELTA);
    }

    @ParameterizedTest
    @ValueSource(floats = {0f, -50f})
    void rejects_withdrawals_that_are_not_positive(float amount) {
        assertFalse(account.withdraw(amount));

        assertEquals(1000f, account.getBalance(), DELTA);
    }

    @Test
    void the_monthly_interest_is_one_twelfth_of_the_annual_rate() {
        account.calculateMonthlyInterest();

        assertEquals(1010f, account.getBalance(), DELTA);
    }

    @Test
    void the_statement_subtracts_the_fee_and_then_applies_the_interest() {
        account.monthlyStatement();

        assertEquals(1010f, account.getBalance(), DELTA);
    }

    @Test
    void transactions_add_up_deposits_and_withdrawals() {
        account.deposit(100f);
        account.withdraw(50f);

        assertEquals(2, account.getNumberOfTransactions());
    }

    @Test
    void printing_shows_every_attribute() {
        String text = account.print();

        assertTrue(text.contains("Balance: 1000"));
        assertTrue(text.contains("Deposits: 0"));
        assertTrue(text.contains("Withdrawals: 0"));
        assertTrue(text.contains("Annual rate: 12"));
        assertTrue(text.contains("Monthly fee: 0"));
    }
}
