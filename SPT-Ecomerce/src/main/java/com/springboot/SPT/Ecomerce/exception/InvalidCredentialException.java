package com.springboot.SPT.Ecomerce.exception;

public class InvalidCredentialException extends RuntimeException {
    public InvalidCredentialException (String message){
        super(message);
    }
}
