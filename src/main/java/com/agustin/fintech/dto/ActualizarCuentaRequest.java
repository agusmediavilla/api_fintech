package com.agustin.fintech.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record ActualizarCuentaRequest(
        @NotBlank String numero,
        @DecimalMin(value = "0.0", inclusive = true) BigDecimal saldo
) {
}
