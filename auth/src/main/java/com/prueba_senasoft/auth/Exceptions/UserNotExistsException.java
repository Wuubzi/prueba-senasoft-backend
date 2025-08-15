package com.prueba_senasoft.auth.Exceptions;

public class UserNotExistsException extends RuntimeException {
    public UserNotExistsException(){
        super("The user does not exist. Please check the provided information.");
    }
}
