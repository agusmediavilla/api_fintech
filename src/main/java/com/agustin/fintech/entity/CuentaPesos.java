package com.agustin.fintech.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("PESOS")
public class CuentaPesos extends Cuenta {
    public CuentaPesos() {
    }

    public CuentaPesos(String numero, BigDecimal saldo, Usuario usuario) {
        super(numero, saldo, usuario);
    }

    @Override
    public TipoCuenta getTipo() {
        return TipoCuenta.PESOS;
    }
}
