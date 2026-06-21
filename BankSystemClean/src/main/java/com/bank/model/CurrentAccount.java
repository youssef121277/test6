package com.bank.model;

/**
 * Current Account - 5% withdrawal fee
 */
public class CurrentAccount extends Account {
    
    private static final double WITHDRAWAL_FEE = 0.05; // 5%
    
    public CurrentAccount() {
        super();
        setType("Current");
    }
    
    public CurrentAccount(String id, String name, double balance) {
        super(id, name, balance, "Current");
    }
    
    public double calculateWithdrawalFee(double amount) {
        return amount * WITHDRAWAL_FEE;
    }
    
    public double getTotalWithdrawAmount(double amount) {
        return amount + calculateWithdrawalFee(amount);
    }
    
    public boolean canWithdraw(double amount) {
        return getBalance() >= getTotalWithdrawAmount(amount);
    }
}