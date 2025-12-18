package com.scheduler.loask.Exceptions.CustomExceptions;

public class DeletionConstraintException extends RuntimeException {
    public DeletionConstraintException(String message){
        super(message);
    }
}
