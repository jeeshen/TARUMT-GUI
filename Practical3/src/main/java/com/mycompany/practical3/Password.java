/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practical3;

/**
 *
 * @author htbac
 */
public class Password {
    private String password;
    
    public Password(String password) throws InvalidPasswordException{
        validatePassword(password);
        password = this.password;
    }
    
    private void validatePassword(String password) throws InvalidPasswordException {
        if (password.length() < 7) {
            throw new InvalidPasswordException("Your password should have at least 7 alpha-numeric characters.");
        }
        if (!password.matches(".*[a-zA-Z].*")) {
            throw new InvalidPasswordException("Your password should have at least 1 letter.");
        }
        if (!password.matches(".*\\d.*")) {
            throw new InvalidPasswordException("Your password should have at least 1 digit.");
        }
        if (password.length() == 0) {
            throw new InvalidPasswordException("Invalid password: password cannot be null or empty string.");
        }
    }
}
