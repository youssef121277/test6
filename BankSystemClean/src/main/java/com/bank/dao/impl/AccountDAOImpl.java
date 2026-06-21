package com.bank.dao.impl;

import com.bank.config.DBConfig;
import com.bank.dao.AccountDAO;
import com.bank.model.Account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountDAOImpl implements AccountDAO {

    @Override
    public void insertAccount(Account account) throws Exception {
        String sql = "INSERT INTO account (id, name, balance, type) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setString(1, account.getId());
            pst.setString(2, account.getName());
            pst.setDouble(3, account.getBalance());
            pst.setString(4, account.getType());
            
            pst.executeUpdate();
        }
    }

    @Override
    public void deleteAccount(String id) throws Exception {
        String sql = "DELETE FROM account WHERE id = ?";
        
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setString(1, id);
            int rowsAffected = pst.executeUpdate();
            
            if (rowsAffected == 0) {
                throw new Exception("No account found with ID: " + id);
            }
        }
    }

    @Override
    public Account searchAccount(String id) throws Exception {
        String sql = "SELECT * FROM account WHERE id = ?";
        
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setString(1, id);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                return new Account(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getDouble("balance"),
                    rs.getString("type")
                );
            }
        }
        return null;
    }

    @Override
    public List<Account> getAllAccounts() throws Exception {
        String sql = "SELECT * FROM account";
        List<Account> accounts = new ArrayList<>();
        
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                accounts.add(new Account(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getDouble("balance"),
                    rs.getString("type")
                ));
            }
        }
        return accounts;
    }

    @Override
    public void updateBalance(String id, double newBalance) throws Exception {
        String sql = "UPDATE account SET balance = ? WHERE id = ?";
        
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setDouble(1, newBalance);
            pst.setString(2, id);
            
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected == 0) {
                throw new Exception("Failed to update balance. Account not found.");
            }
        }
    }
}