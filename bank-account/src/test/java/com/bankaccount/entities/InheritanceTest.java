package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class InheritanceTest {

    private static final float DELTA = 0.01f;

    private List<Account> theThreeAccounts() {
        return List.of(
                new Account(20000f, 12f),
                new SavingsAccount(20000f, 12f),
                new CheckingAccount(20000f, 12f));
    }

    @Test
    void both_subclasses_are_accounts() {
        assertInstanceOf(Account.class, new SavingsAccount(1000f, 12f));
        assertInstanceOf(Account.class, new CheckingAccount(1000f, 12f));
    }

    @Test
    void any_account_responds_to_the_basic_operations() {
        for (Account account : theThreeAccounts()) {
            assertTrue(account.deposit(1000f));
            assertTrue(account.withdraw(500f));
            assertNotNull(account.print());
        }
    }

    @Test
    void the_statement_applies_the_interest_across_the_hierarchy() {
        for (Account account : theThreeAccounts()) {
            account.monthlyStatement();

            assertEquals(20200f, account.getBalance(), DELTA);
        }
    }

    @Test
    void every_account_prints_its_own_information() {
        Account base = new Account(20000f, 12f);
        Account savings = new SavingsAccount(20000f, 12f);
        Account checking = new CheckingAccount(20000f, 12f);

        assertTrue(base.print().contains("Annual rate:"));
        assertTrue(savings.print().contains("Transactions:"));
        assertTrue(checking.print().contains("Overdraft:"));
    }
}
