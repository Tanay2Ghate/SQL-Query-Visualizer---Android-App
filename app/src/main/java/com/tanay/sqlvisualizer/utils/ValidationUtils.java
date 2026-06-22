package com.tanay.sqlvisualizer.utils;

public class ValidationUtils {
    public static boolean isValidQuery(String query) {
        if (query == null || query.trim().isEmpty()) return false;
        String upper = query.trim().toUpperCase();
        
        if (!upper.startsWith("SELECT") && !upper.startsWith("INSERT") && 
            !upper.startsWith("UPDATE") && !upper.startsWith("DELETE")) {
            return false;
        }
        
        if (upper.startsWith("SELECT") && !upper.contains(" FROM ")) {
            return false; // Basic SELECT must have FROM
        }
        
        return true;
    }
}
