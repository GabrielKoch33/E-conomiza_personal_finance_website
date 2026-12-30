package com.gabriel.economiza.exceptions.transacao;

import com.gabriel.economiza.exceptions.EconomizaException;

public abstract class TransacaoException extends EconomizaException {
    protected TransacaoException(String message) {
        super(message);
    }
}
