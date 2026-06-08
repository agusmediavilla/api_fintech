package com.agustin.fintech.exception;

public class CuentaNoEncontradaException extends RuntimeException {
    public CuentaNoEncontradaException(Long id) {
        super("Cuenta no encontrada con id: " + id);
    }
}
