package com.initial.firsr.app.exception;

//CUSTOM EXCEPTION
public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String message) {
        super(message);
    }
}
