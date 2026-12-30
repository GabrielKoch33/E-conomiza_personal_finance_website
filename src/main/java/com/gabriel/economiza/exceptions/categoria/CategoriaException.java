package com.gabriel.economiza.exceptions.categoria;

import com.gabriel.economiza.exceptions.EconomizaException;

public abstract class CategoriaException extends EconomizaException {
    protected CategoriaException(String message) {
        super(message);
    }
}
