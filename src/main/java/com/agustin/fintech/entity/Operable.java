package com.agustin.fintech.entity;

import java.math.BigDecimal;

public interface Operable {
    void depositar(BigDecimal monto);
    void extraer(BigDecimal monto);
}
