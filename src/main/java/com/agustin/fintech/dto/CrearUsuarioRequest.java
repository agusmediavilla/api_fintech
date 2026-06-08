package com.agustin.fintech.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CrearUsuarioRequest(
        @NotBlank String nombre,
        @NotBlank String apellido,
        @Email @NotBlank String email
) {
}
