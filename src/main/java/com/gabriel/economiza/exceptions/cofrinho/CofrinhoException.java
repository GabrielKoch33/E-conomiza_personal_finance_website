package com.gabriel.economiza.exceptions.cofrinho;

import com.gabriel.economiza.exceptions.EconomizaException;

public abstract class CofrinhoException extends EconomizaException {
    protected CofrinhoException(String message) {
        super(message);
    }
}
