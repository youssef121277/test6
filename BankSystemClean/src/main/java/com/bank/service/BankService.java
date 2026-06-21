package com.bank.service;

import com.bank.dao.AccountDAO;
import com.bank.dao.impl.AccountDAOImpl;
import com.bank.model.Account;

import java.util.List;


public class BankService {
    
    private final AccountDAO accountDAO;
    
    public BankService() {
        this.accountDAO = new AccountDAOImpl();
    }
    
    // ==================== CRUD Operations ====================
    
    public void insertAccount(Account account) throws Exception {
        accountDAO.insertAccount(account);
    }
    
    public void deleteAccount(String id) throws Exception {
        accountDAO.deleteAccount(id);
    }
    
    public Account searchAccount(String id) throws Exception {
        return accountDAO.searchAccount(id);
    }
    
    public List<Account> getAllAccounts() throws Exception {
        return accountDAO.getAllAccounts();
    }
    
    // ==================== Bank Operations (Business Logic) ====================
    
   
    public void deposit(String id, double amount) throws Exception {
        Account account = accountDAO.searchAccount(id);
        if (account == null) {
            throw new Exception("Account not found with ID: " + id);
        }
        
        // Business Logic: Add amount to balance
        double newBalance = account.getBalance() + amount;
        
        // Update in Database
        accountDAO.updateBalance(id, newBalance);
    }
    
  
    public void withdraw(String id, double amount) throws Exception {
        Account account = accountDAO.searchAccount(id);
        if (account == null) {
            throw new Exception("Account not found with ID: " + id);
        }
        
        double amountToDeduct = amount;
        
        // Business Logic: Current Account has 5% withdrawal fee
        if (account.getType().equalsIgnoreCase("Current")) {
            double fee = amount * 0.05;
            amountToDeduct = amount + fee;
        }
        
        // Check if balance is sufficient
        if (account.getBalance() < amountToDeduct) {
            throw new Exception("Insufficient balance. Required: " + amountToDeduct + 
                              " (Balance: " + account.getBalance() + ")");
        }
        
        // Calculate new balance and update
        double newBalance = account.getBalance() - amountToDeduct;
        accountDAO.updateBalance(id, newBalance);
    }
}