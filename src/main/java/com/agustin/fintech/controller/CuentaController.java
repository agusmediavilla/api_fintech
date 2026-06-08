package com.agustin.fintech.controller;

import com.agustin.fintech.dto.ActualizarCuentaRequest;
import com.agustin.fintech.dto.CrearCuentaRequest;
import com.agustin.fintech.dto.CuentaResponse;
import com.agustin.fintech.service.CuentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
@Tag(name = "Cuentas", description = "Gestión de cuentas fintech")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GetMapping
    @Operation(summary = "Listar cuentas", description = "Lista cuentas. Si la cuenta es en dólares, muestra saldo pesificado con dólar MEP compra.")
    public List<CuentaResponse> listar() {
        return cuentaService.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear cuenta")
    public CuentaResponse crear(@Valid @RequestBody CrearCuentaRequest request) {
        return cuentaService.crear(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cuenta por ID")
    public CuentaResponse buscarPorId(@PathVariable Long id) {
        return cuentaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cuenta")
    public CuentaResponse actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarCuentaRequest request) {
        return cuentaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar cuenta")
    public void eliminar(@PathVariable Long id) {
        cuentaService.eliminar(id);
    }
}
