package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SavingsAccountTest {

    private static final float DELTA = 0.01f;

    private SavingsAccount activeAccount() {
        return new SavingsAccount(15000f, 12f);
    }

    private SavingsAccount inactiveAccount() {
        return new SavingsAccount(5000f, 12f);
    }

    @Test
    void is_active_when_the_balance_reaches_the_minimum() {
        assertTrue(activeAccount().isActive());
    }

    @Test
    void is_active_exactly_at_the_minimum_balance() {
        assertTrue(new SavingsAccount(10000f, 12f).isActive());
    }

    @Test
    void is_inactive_when_the_balance_is_below_the_minimum() {
        assertFalse(inactiveAccount().isActive());
    }

    @Test
    void an_active_account_accepts_deposits() {
        SavingsAccount account = activeAccount();

        assertTrue(account.deposit(1000f));
        assertEquals(16000f, account.getBalance(), DELTA);
    }

    @Test
    void an_inactive_account_rejects_deposits() {
        SavingsAccount account = inactiveAccount();

        assertFalse(account.deposit(1000f));
        assertEquals(5000f, account.getBalance(), DELTA);
        assertEquals(0, account.getNumberOfDeposits());
    }

    @Test
    void an_active_account_accepts_withdrawals() {
        SavingsAccount account = activeAccount();

        assertTrue(account.withdraw(1000f));
        assertEquals(14000f, account.getBalance(), DELTA);
    }

    @Test
    void an_inactive_account_rejects_withdrawals() {
        SavingsAccount account = inactiveAccount();

        assertFalse(account.withdraw(1000f));
        assertEquals(5000f, account.getBalance(), DELTA);
        assertEquals(0, account.getNumberOfWithdrawals());
    }

    @Test
    void still_honours_the_balance_limit_when_withdrawing() {
        assertFalse(activeAccount().withdraw(20000f));
    }

    @Test
    void up_to_four_withdrawals_are_free() {
        SavingsAccount account = activeAccount();
        for (int i = 0; i < 4; i++) {
            account.withdraw(100f);
        }

        account.monthlyStatement();

        assertEquals(0f, account.getMonthlyFee(), DELTA);
    }

    @Test
    void every_withdrawal_beyond_the_fourth_costs_one_thousand() {
        SavingsAccount account = activeAccount();
        for (int i = 0; i < 6; i++) {
            account.withdraw(100f);
        }

        account.monthlyStatement();

        assertEquals(2000f, account.getMonthlyFee(), DELTA);
    }

    @Test
    void the_statement_charges_the_fee_and_applies_the_interest() {
        SavingsAccount account = new SavingsAccount(20000f, 12f);
        for (int i = 0; i < 5; i++) {
            account.withdraw(1000f);
        }

        account.monthlyStatement();

        assertEquals(14140f, account.getBalance(), DELTA);
    }

    @Test
    void the_statement_deactivates_the_account_when_the_balance_drops() {
        SavingsAccount account = new SavingsAccount(10500f, 12f);
        account.withdraw(1000f);

        account.monthlyStatement();

        assertFalse(account.isActive());
    }

    @Test
    void the_statement_keeps_the_account_active_when_the_balance_holds() {
        SavingsAccount account = activeAccount();

        account.monthlyStatement();

        assertTrue(account.isActive());
    }

    @Test
    void printing_shows_balance_fee_and_transactions() {
        SavingsAccount account = activeAccount();
        account.deposit(1000f);
        account.withdraw(500f);

        String text = account.print();

        assertTrue(text.contains("Balance:"));
        assertTrue(text.contains("Monthly fee:"));
        assertTrue(text.contains("Transactions: 2"));
    }
}
