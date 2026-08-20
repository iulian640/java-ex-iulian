package com.bankaccount.entities;

public class CheckingAccount extends Account {

    private float overdraft = 0;

    public CheckingAccount(float balance, float annualRate) {
        super(balance, annualRate);
    }

    @Override
    public boolean withdraw(float amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount <= balance) {
            return super.withdraw(amount);
        }
        overdraft += amount - balance;
        balance = 0;
        numberOfWithdrawals++;
        return true;
    }

    @Override
    public boolean deposit(float amount) {
        if (amount <= 0) {
            return false;
        }
        if (overdraft == 0) {
            return super.deposit(amount);
        }
        float remainder = amount - overdraft;
        overdraft = Math.max(0, overdraft - amount);
        numberOfDeposits++;
        if (remainder > 0) {
            balance += remainder;
        }
        return true;
    }

    @Override
    public void monthlyStatement() {
        super.monthlyStatement();
    }

    @Override
    public String print() {
        return String.format("Balance: %.2f%nMonthly fee: %.2f%nTransactions: %d%nOverdraft: %.2f",
                balance, monthlyFee, getNumberOfTransactions(), overdraft);
    }

    public float getOverdraft() {
        return overdraft;
    }
}
