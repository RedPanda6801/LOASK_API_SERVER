package com.scheduler.loask.Exceptions.CustomExceptions;

public class ValidationException extends RuntimeException{
    public ValidationException(String message){
        super(message);
    }
}
