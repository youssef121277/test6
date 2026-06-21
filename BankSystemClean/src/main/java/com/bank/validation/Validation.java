package com.bank.validation;


public class Validation {
    
    public static boolean isValidId(String id) {
        return id != null && !id.trim().isEmpty();
    }
    
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }
    
    public static boolean isValidAmount(String amountText) {
        if (amountText == null || amountText.trim().isEmpty()) {
            return false;
        }
        try {
            double amount = Double.parseDouble(amountText);
            return amount > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public static boolean isValidBalance(String balanceText) {
        if (balanceText == null || balanceText.trim().isEmpty()) {
            return false;
        }
        try {
            double balance = Double.parseDouble(balanceText);
            return balance >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public static boolean isValidFields(String... fields) {
        for (String field : fields) {
            if (field == null || field.trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }
}