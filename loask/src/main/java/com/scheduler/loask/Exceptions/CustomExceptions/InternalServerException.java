package com.scheduler.loask.Exceptions.CustomExceptions;

public class InternalServerException extends RuntimeException{
    public InternalServerException(String message){
        super(message);
    }
}
