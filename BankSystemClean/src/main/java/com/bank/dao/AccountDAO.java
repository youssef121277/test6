package com.bank.dao;

import com.bank.model.Account;
import java.util.List;

public interface AccountDAO {
    void insertAccount(Account account) throws Exception;
    void deleteAccount(String id) throws Exception;
    Account searchAccount(String id) throws Exception;
    List<Account> getAllAccounts() throws Exception;
    void updateBalance(String id , double newBalance) throws Exception;


    
}
