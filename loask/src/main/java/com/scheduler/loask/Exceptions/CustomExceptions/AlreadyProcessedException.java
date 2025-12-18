package com.scheduler.loask.Exceptions.CustomExceptions;

public class AlreadyProcessedException extends RuntimeException {
    public AlreadyProcessedException(String message) {
        super(message);
    }
}