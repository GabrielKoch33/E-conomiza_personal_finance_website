package com.gabriel.economiza.exceptions.meta;

import com.gabriel.economiza.exceptions.EconomizaException;

public abstract class MetaException extends EconomizaException {
    protected MetaException(String message) {
        super(message);
    }
}
