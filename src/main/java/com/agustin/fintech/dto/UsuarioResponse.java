package com.agustin.fintech.dto;

public record UsuarioResponse(
        Long id,
        String nombre,
        String apellido,
        String email
) {
}
