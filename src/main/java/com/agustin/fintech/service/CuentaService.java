package com.agustin.fintech.service;

import com.agustin.fintech.dto.ActualizarCuentaRequest;
import com.agustin.fintech.dto.CrearCuentaRequest;
import com.agustin.fintech.dto.CuentaResponse;
import com.agustin.fintech.entity.*;
import com.agustin.fintech.exception.CuentaNoEncontradaException;
import com.agustin.fintech.repository.CuentaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CuentaService {

    private final CuentaRepository cuentaRepository;
    private final UsuarioService usuarioService;
    private final DolarApiService dolarApiService;

    public CuentaService(CuentaRepository cuentaRepository, UsuarioService usuarioService, DolarApiService dolarApiService) {
        this.cuentaRepository = cuentaRepository;
        this.usuarioService = usuarioService;
        this.dolarApiService = dolarApiService;
    }

    public List<CuentaResponse> listar() {
        return cuentaRepository.findAll().stream().map(this::toResponse).toList();
    }

    public CuentaResponse buscarPorId(Long id) {
        return toResponse(buscarEntidadPorId(id));
    }

    public CuentaResponse crear(CrearCuentaRequest request) {
        Usuario usuario = usuarioService.buscarEntidadPorId(request.usuarioId());
        Cuenta cuenta = switch (request.tipo()) {
            case PESOS -> new CuentaPesos(request.numero(), request.saldo(), usuario);
            case DOLARES -> new CuentaDolares(request.numero(), request.saldo(), usuario);
        };
        return toResponse(cuentaRepository.save(cuenta));
    }

    public CuentaResponse actualizar(Long id, ActualizarCuentaRequest request) {
        Cuenta cuenta = buscarEntidadPorId(id);
        cuenta.setNumero(request.numero());
        cuenta.setSaldo(request.saldo());
        return toResponse(cuentaRepository.save(cuenta));
    }

    public void eliminar(Long id) {
        Cuenta cuenta = buscarEntidadPorId(id);
        cuentaRepository.delete(cuenta);
    }

    public Cuenta buscarEntidadPorId(Long id) {
        return cuentaRepository.findById(id)
                .orElseThrow(() -> new CuentaNoEncontradaException(id));
    }

    public BigDecimal convertirDolaresAPesos(BigDecimal saldoUsd, BigDecimal cotizacionCompra) {
        if (saldoUsd == null || cotizacionCompra == null) {
            throw new IllegalArgumentException("Saldo y cotización son obligatorios");
        }
        return saldoUsd.multiply(cotizacionCompra);
    }

    private CuentaResponse toResponse(Cuenta cuenta) {
        BigDecimal cotizacion = null;
        BigDecimal saldoPesificado;

        if (cuenta.getTipo() == TipoCuenta.DOLARES) {
            cotizacion = dolarApiService.obtenerCompraMep();
            saldoPesificado = convertirDolaresAPesos(cuenta.getSaldo(), cotizacion);
        } else {
            saldoPesificado = cuenta.getSaldo();
        }

        Usuario usuario = cuenta.getUsuario();
        String nombreCompleto = usuario.getNombre() + " " + usuario.getApellido();

        return new CuentaResponse(
                cuenta.getId(),
                cuenta.getNumero(),
                cuenta.getSaldo(),
                cuenta.getTipo(),
                usuario.getId(),
                nombreCompleto,
                cotizacion,
                saldoPesificado
        );
    }
}
