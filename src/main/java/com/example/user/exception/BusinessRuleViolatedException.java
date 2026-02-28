package com.example.user.exception;

public class BusinessRuleViolatedException extends RuntimeException {

    public BusinessRuleViolatedException(String message) {
        super(message);
    }

}