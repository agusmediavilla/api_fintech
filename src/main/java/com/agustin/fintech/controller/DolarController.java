package com.agustin.fintech.controller;

import com.agustin.fintech.dto.DolarResponse;
import com.agustin.fintech.service.DolarApiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dolar")
@Tag(name = "Dólar", description = "Consulta de cotización externa DolarAPI")
public class DolarController {

    private final DolarApiService dolarApiService;

    public DolarController(DolarApiService dolarApiService) {
        this.dolarApiService = dolarApiService;
    }

    @GetMapping("/mep")
    @Operation(summary = "Obtener dólar MEP", description = "Consulta DolarAPI y devuelve la cotización del dólar MEP/bolsa")
    public DolarResponse obtenerMep() {
        return dolarApiService.obtenerDolarMep();
    }
}
