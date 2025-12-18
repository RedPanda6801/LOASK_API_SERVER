package com.scheduler.loask.Exceptions.CustomExceptions;

public class DataOverflowException extends RuntimeException {
    public DataOverflowException(String message){
        super(message);
    }
}