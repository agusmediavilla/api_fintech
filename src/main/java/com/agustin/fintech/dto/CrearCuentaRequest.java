package com.agustin.fintech.dto;

import com.agustin.fintech.entity.TipoCuenta;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CrearCuentaRequest(
        @NotBlank String numero,
        @NotNull @DecimalMin(value = "0.0", inclusive = true) BigDecimal saldo,
        @NotNull TipoCuenta tipo,
        @NotNull Long usuarioId
) {
}
