package com.agustin.fintech.dto;

import com.agustin.fintech.entity.TipoCuenta;

import java.math.BigDecimal;

public record CuentaResponse(
        Long id,
        String numero,
        BigDecimal saldo,
        TipoCuenta tipo,
        Long usuarioId,
        String usuario,
        BigDecimal cotizacionMepCompra,
        BigDecimal saldoPesificado
) {
}
