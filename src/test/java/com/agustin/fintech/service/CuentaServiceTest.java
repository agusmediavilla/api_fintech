package com.agustin.fintech.service;

import com.agustin.fintech.exception.CuentaNoEncontradaException;
import com.agustin.fintech.repository.CuentaRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CuentaServiceTest {

    @Test
    void debeConvertirDolaresAPesos() {
        CuentaRepository cuentaRepository = mock(CuentaRepository.class);
        UsuarioService usuarioService = mock(UsuarioService.class);
        DolarApiService dolarApiService = mock(DolarApiService.class);
        CuentaService cuentaService = new CuentaService(cuentaRepository, usuarioService, dolarApiService);

        BigDecimal resultado = cuentaService.convertirDolaresAPesos(
                new BigDecimal("1000"),
                new BigDecimal("1185.50")
        );

        assertEquals(new BigDecimal("1185500.00"), resultado);
    }

    @Test
    void debeLanzarCuentaNoEncontrada() {
        CuentaRepository cuentaRepository = mock(CuentaRepository.class);
        UsuarioService usuarioService = mock(UsuarioService.class);
        DolarApiService dolarApiService = mock(DolarApiService.class);
        CuentaService cuentaService = new CuentaService(cuentaRepository, usuarioService, dolarApiService);

        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaService.buscarEntidadPorId(99L));
    }
}
