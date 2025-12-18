package com.scheduler.loask.Exceptions.CustomExceptions;

public class TokenCreationException extends RuntimeException{
    public TokenCreationException(String message){
        super(message);
    }
}
