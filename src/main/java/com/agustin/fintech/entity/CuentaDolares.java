package com.agustin.fintech.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("DOLARES")
public class CuentaDolares extends Cuenta {
    public CuentaDolares() {
    }

    public CuentaDolares(String numero, BigDecimal saldo, Usuario usuario) {
        super(numero, saldo, usuario);
    }

    @Override
    public TipoCuenta getTipo() {
        return TipoCuenta.DOLARES;
    }
}
