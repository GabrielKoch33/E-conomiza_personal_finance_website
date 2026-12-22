package com.gabriel.economiza.exceptions;

public abstract class EconomizaException extends RuntimeException {
    protected EconomizaException(String message) {
        super(message);
    }
}
