package com.ibancoder.backend.models;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import lombok.Getter;
//import lombok.Setter;

@Entity
//@Getter
//@Setter
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private String id;
    private String cliente;
    private LocalDate fecha;
    private BigDecimal base;
    private BigDecimal impuesto;
    private BigDecimal total;
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getCliente() {
        return cliente;
    }
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public BigDecimal getBase() {
        return base;
    }
    public void setBase(BigDecimal base) {
        this.base = base;
    }
    public BigDecimal getImpuesto() {
        return impuesto;
    }
    public void setImpuesto(BigDecimal impuesto) {
        this.impuesto = impuesto;
    }
    public BigDecimal getTotal() {
        return total;
    }
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

}
