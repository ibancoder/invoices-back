package com.ibancoder.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ibancoder.backend.models.Factura;

public interface FacturaRepository extends JpaRepository<Factura, String> {

    
}
