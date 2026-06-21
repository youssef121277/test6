package com.bank.model;


public class SavingAccount extends Account {
    
    public SavingAccount() {
        super();
        setType("Saving");
    }
    
    public SavingAccount(String id, String name, double balance) {
        super(id, name, balance, "Saving");
    }
    
    public boolean canWithdraw(double amount) {
        return getBalance() >= amount;
    }
}