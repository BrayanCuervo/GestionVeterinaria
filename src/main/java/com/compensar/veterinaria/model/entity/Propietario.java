
package com.compensar.veterinaria.model.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;
 
@Entity
@Table(name = "propietario")
public class Propietario {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_propietario")
    private Long idPropietario;
    
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Column(name = "numero_documento")
    private String numeroDocumento;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String email;
    private String direccion;
 
    @OneToMany(mappedBy = "propietario", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Mascota> mascotas;
 
    public Long getIdPropietario() {
        return idPropietario;
    }
 
    public void setIdPropietario(Long idPropietario) {
        this.idPropietario = idPropietario;
    }
 
    public String getTipoDocumento() {
        return tipoDocumento;
    }
 
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
 
    public String getNumeroDocumento() {
        return numeroDocumento;
    }
 
    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }
 
    public String getNombres() {
        return nombres;
    }
 
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
 
    public String getApellidos() {
        return apellidos;
    }
 
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
 
    public String getTelefono() {
        return telefono;
    }
 
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
 
    public String getEmail() {
        return email;
    }
 
    public void setEmail(String email) {
        this.email = email;
    }
 
    public String getDireccion() {
        return direccion;
    }
 
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
 
    public List<Mascota> getMascotas() {
        return mascotas;
    }
 
    public void setMascotas(List<Mascota> mascotas) {
        this.mascotas = mascotas;
    }
}
