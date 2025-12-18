package com.scheduler.loask.Exceptions.CustomExceptions;

public class DataAccessException extends RuntimeException {
    public DataAccessException(String message){
        super(message);
    }
}
