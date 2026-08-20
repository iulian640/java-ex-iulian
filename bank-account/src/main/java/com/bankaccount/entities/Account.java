package com.bankaccount.entities;

public class Account {

    private static final float MONTHS_PER_YEAR = 12f;
    private static final float PERCENT = 100f;

    protected float balance;
    protected int numberOfDeposits = 0;
    protected int numberOfWithdrawals = 0;
    protected float annualRate;
    protected float monthlyFee = 0;

    public Account(float balance, float annualRate) {
        this.balance = balance;
        this.annualRate = annualRate;
    }

    public boolean deposit(float amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        numberOfDeposits++;
        return true;
    }

    public boolean withdraw(float amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        numberOfWithdrawals++;
        return true;
    }

    public void calculateMonthlyInterest() {
        float monthlyRate = annualRate / MONTHS_PER_YEAR / PERCENT;
        balance += balance * monthlyRate;
    }

    public void monthlyStatement() {
        balance -= monthlyFee;
        calculateMonthlyInterest();
    }

    public String print() {
        return String.format("Balance: %.2f%nDeposits: %d%nWithdrawals: %d%n"
                + "Annual rate: %.2f%nMonthly fee: %.2f",
                balance, numberOfDeposits, numberOfWithdrawals, annualRate, monthlyFee);
    }

    public float getBalance() {
        return balance;
    }

    public int getNumberOfDeposits() {
        return numberOfDeposits;
    }

    public int getNumberOfWithdrawals() {
        return numberOfWithdrawals;
    }

    public float getAnnualRate() {
        return annualRate;
    }

    public float getMonthlyFee() {
        return monthlyFee;
    }

    public int getNumberOfTransactions() {
        return numberOfDeposits + numberOfWithdrawals;
    }
}
