package com.ejemplo.chatia.domain.exception;

public class MensajeInvalidoException extends RuntimeException {
    public MensajeInvalidoException(String detalle) {
        super(detalle);
    }
}
