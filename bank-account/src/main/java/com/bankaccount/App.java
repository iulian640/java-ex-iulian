package com.bankaccount;

import java.util.List;

import com.bankaccount.entities.Account;
import com.bankaccount.entities.CheckingAccount;
import com.bankaccount.entities.SavingsAccount;

public class App {

    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(15000f, 6f);
        savings.deposit(2000f);
        for (int i = 0; i < 5; i++) {
            savings.withdraw(500f);
        }

        CheckingAccount checking = new CheckingAccount(1000f, 6f);
        checking.withdraw(1500f);
        checking.deposit(300f);

        for (Account account : List.of(savings, checking)) {
            account.monthlyStatement();
            System.out.println(account.getClass().getSimpleName());
            System.out.println(account.print());
            System.out.println();
        }
    }
}
