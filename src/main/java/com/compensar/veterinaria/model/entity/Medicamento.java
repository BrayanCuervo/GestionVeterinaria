package com.compensar.veterinaria.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "medicamento")
public class Medicamento {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMedicamento;
    private String nombre;
    private String tipo;
    private String presentacion;
    private String descripcion;
 
    // getters y setters
 
    public Long getIdMedicamento() {
        return idMedicamento;
    }
 
    public void setIdMedicamento(Long idMedicamento) {
        this.idMedicamento = idMedicamento;
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    public String getTipo() {
        return tipo;
    }
 
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
 
    public String getPresentacion() {
        return presentacion;
    }
 
    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }
 
    public String getDescripcion() {
        return descripcion;
    }
 
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}
