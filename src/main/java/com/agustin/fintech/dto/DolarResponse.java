package com.agustin.fintech.dto;

import java.math.BigDecimal;

public record DolarResponse(
        String moneda,
        String casa,
        String nombre,
        BigDecimal compra,
        BigDecimal venta,
        String fechaActualizacion
) {
}
