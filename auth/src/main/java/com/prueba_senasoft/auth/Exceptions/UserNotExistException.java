package com.prueba_senasoft.auth.Exceptions;

public class UserNotExistException extends RuntimeException{
    public UserNotExistException(){
        super("The user does not exist. Please check your credentials");
    }
}
