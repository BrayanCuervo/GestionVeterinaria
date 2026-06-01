package com.compensar.veterinaria.model.entity;
 
import jakarta.persistence.*;
import java.time.LocalDate;
 
@Entity
@Table(name = "tratamiento")
public class Tratamiento {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tratamiento")
    private Long idTratamiento;
 
    @ManyToOne
    @JoinColumn(name = "id_historial")
    private HistorialClinico historialClinico;
    @ManyToOne
    @JoinColumn(name = "id_medicamento")
    private Medicamento medicamento;
 
    private String dosis;
    private LocalDate frecuencia;
    private LocalDate duracion;
    private String indicadores;
 
    // getters y setters
 
    public Long getIdTratamiento() {
        return idTratamiento;
    }
 
    public void setIdTratamiento(Long idTratamiento) {
        this.idTratamiento = idTratamiento;
    }
 
    public HistorialClinico getHistorialClinico() {
        return historialClinico;
    }
 
    public void setHistorialClinico(HistorialClinico historialClinico) {
        this.historialClinico = historialClinico;
    }
 
    public Medicamento getMedicamento() {
        return medicamento;
    }
 
    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }
 
    public String getDosis() {
        return dosis;
    }
 
    public void setDosis(String dosis) {
        this.dosis = dosis;
    }
 
    public LocalDate getFrecuencia() {
        return frecuencia;
    }
 
    public void setFrecuencia(LocalDate frecuencia) {
        this.frecuencia = frecuencia;
    }
 
    public LocalDate getDuracion() {
        return duracion;
    }
 
    public void setDuracion(LocalDate duracion) {
        this.duracion = duracion;
    }
 
    public String getIndicadores() {
        return indicadores;
    }
 
    public void setIndicadores(String indicadores) {
        this.indicadores = indicadores;
    }

}