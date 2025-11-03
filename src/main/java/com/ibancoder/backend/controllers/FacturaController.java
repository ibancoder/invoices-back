package com.ibancoder.backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ibancoder.backend.models.Factura;
import com.ibancoder.backend.repositories.FacturaRepository;

public class FacturaController {
    
    private final FacturaRepository facturaRepository;

    public FacturaController(FacturaRepository facturaRepository) {
        this.facturaRepository = facturaRepository;
    }

    @GetMapping
    public List<Factura> getFacturas() {
        return facturaRepository.findAll();
    }    

    @PostMapping
    public Factura createFactura(@RequestBody Factura factura) {
        return facturaRepository.save(factura);
    }
}
