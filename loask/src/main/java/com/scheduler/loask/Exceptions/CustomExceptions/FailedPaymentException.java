package com.scheduler.loask.Exceptions.CustomExceptions;

public class FailedPaymentException extends RuntimeException {
    public FailedPaymentException(String message){
        super(message);
    }
}
