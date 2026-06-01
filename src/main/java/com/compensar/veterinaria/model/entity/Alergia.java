
package com.compensar.veterinaria.model.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "alergia")
public class Alergia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alergia")
    private Long idAlergia;

    private String nombre;
    private String descripcion;

    @OneToMany(mappedBy = "alergia")
    private List<MascotaAlergia> mascotas;

     // Getters y Setters

    public Long getIdAlergia() {
        return idAlergia;
    }

    public void setIdAlergia(Long idAlergia) {
        this.idAlergia = idAlergia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<MascotaAlergia> getMascotas() {
        return mascotas;
    }

    public void setMascotas(List<MascotaAlergia> mascotas) {
        this.mascotas = mascotas;
    }
}
