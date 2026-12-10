package com.clinica.veterinaria.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "medicamentos")
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String laboratorio;
    private Integer stock;
    private Double precio;
    private Boolean requiereReceta = false;

    public Medicamento() {}

    public Medicamento(Long id, String nombre, String laboratorio, Integer stock, Double precio, Boolean requiereReceta) {
        this.id = id;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.stock = stock;
        this.precio = precio;
        this.requiereReceta = requiereReceta;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getLaboratorio() { return laboratorio; }
    public void setLaboratorio(String laboratorio) { this.laboratorio = laboratorio; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Boolean getRequiereReceta() { return requiereReceta; }
    public void setRequiereReceta(Boolean requiereReceta) { this.requiereReceta = requiereReceta; }
}