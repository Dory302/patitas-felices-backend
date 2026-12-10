package com.clinica.veterinaria.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "recetas")
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fechaEmision;
    private String mascotaNombre;
    private String medicamentoNombre;
    private String dosis;
    private String indicaciones;

    public Receta() {}

    public Receta(Long id, String fechaEmision, String mascotaNombre, String medicamentoNombre, String dosis, String indicaciones) {
        this.id = id;
        this.fechaEmision = fechaEmision;
        this.mascotaNombre = mascotaNombre;
        this.medicamentoNombre = medicamentoNombre;
        this.dosis = dosis;
        this.indicaciones = indicaciones;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(String fechaEmision) { this.fechaEmision = fechaEmision; }
    public String getMascotaNombre() { return mascotaNombre; }
    public void setMascotaNombre(String mascotaNombre) { this.mascotaNombre = mascotaNombre; }
    public String getMedicamentoNombre() { return medicamentoNombre; }
    public void setMedicamentoNombre(String medicamentoNombre) { this.medicamentoNombre = medicamentoNombre; }
    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }
    public String getIndicaciones() { return indicaciones; }
    public void setIndicaciones(String indicaciones) { this.indicaciones = indicaciones; }
}