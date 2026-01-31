package org.example;

public class EmailValidator {
    public boolean isValid(String email) {
        int atIndex = email.indexOf('@');
        int dotIndex = email.indexOf('.');
        return atIndex > 0 && dotIndex > atIndex;
    }
}