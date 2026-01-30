package com.bank.bankapps;
import java.util.*;

import java.util.*;

public class UserAccount {
    private String name;
    private double balance;
    private List<Integer> transactions;

    public UserAccount(String name, double balance, List<Integer> transactions) {
        this.name = name;
        this.balance = balance;
        // We wrap it in a new ArrayList to make sure we can add items later
        this.transactions = new ArrayList<>(transactions); 
    }

    public String getName() { return name; }
    public double getBalance() { return balance; }
    public List<Integer> getTransactions() { return transactions; }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // IMPORTANT: This method allows the list to grow!
    public void addTransaction(int amount) {
        this.transactions.add(amount);
    }
}







































