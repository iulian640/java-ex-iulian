package com.bankaccount.entities;

public class SavingsAccount extends Account {

    private static final float MINIMUM_ACTIVE_BALANCE = 10000f;
    private static final int FREE_WITHDRAWALS = 4;
    private static final float FEE_PER_EXTRA_WITHDRAWAL = 1000f;

    private boolean active;

    public SavingsAccount(float balance, float annualRate) {
        super(balance, annualRate);
        updateStatus();
    }

    @Override
    public boolean deposit(float amount) {
        if (!active) {
            return false;
        }
        return super.deposit(amount);
    }

    @Override
    public boolean withdraw(float amount) {
        if (!active) {
            return false;
        }
        return super.withdraw(amount);
    }

    @Override
    public void monthlyStatement() {
        int extraWithdrawals = numberOfWithdrawals - FREE_WITHDRAWALS;
        if (extraWithdrawals > 0) {
            monthlyFee += extraWithdrawals * FEE_PER_EXTRA_WITHDRAWAL;
        }
        super.monthlyStatement();
        updateStatus();
    }

    @Override
    public String print() {
        return String.format("Balance: %.2f%nMonthly fee: %.2f%nTransactions: %d",
                balance, monthlyFee, getNumberOfTransactions());
    }

    public boolean isActive() {
        return active;
    }

    private void updateStatus() {
        active = balance >= MINIMUM_ACTIVE_BALANCE;
    }
}
