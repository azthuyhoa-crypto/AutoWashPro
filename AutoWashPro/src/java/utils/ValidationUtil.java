/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author NQ9
 */
public class ValidationUtil {
    public static boolean isBlank(String Value){
        return Value == null || Value.trim().isEmpty();
    }
    public static boolean  isValidEmail(String email){
        if(isBlank(email)){
            return false;
        }
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }
    
    public static boolean isValidPhone(String phone){
        if(isBlank(phone)){
            return false;
        }
        return phone.matches("^[0-9]{9,12}$");
    }
    
    public static boolean isPositiveInt(int value){
        return value>0;
    }
    public static boolean isNonNegativeDouble(double value){
        return value>=0;
    }
}
