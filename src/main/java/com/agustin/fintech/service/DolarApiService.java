package com.agustin.fintech.service;

import com.agustin.fintech.dto.DolarResponse;
import com.agustin.fintech.exception.DolarApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Service
public class DolarApiService {

    private final RestTemplate restTemplate;
    private final String dolarApiUrl;

    public DolarApiService(RestTemplate restTemplate,
                           @Value("${app.dolar-api.url}") String dolarApiUrl) {
        this.restTemplate = restTemplate;
        this.dolarApiUrl = dolarApiUrl;
    }

    public DolarResponse obtenerDolarMep() {
        try {
            DolarResponse response = restTemplate.getForObject(dolarApiUrl, DolarResponse.class);
            if (response == null || response.compra() == null) {
                throw new IllegalStateException("DolarAPI no devolvió cotización de compra");
            }
            return response;
        } catch (Exception ex) {
            throw new DolarApiException("No se pudo obtener la cotización del dólar MEP", ex);
        }
    }

    public BigDecimal obtenerCompraMep() {
        return obtenerDolarMep().compra();
    }
}
