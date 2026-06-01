package com.compensar.veterinaria.model.entity;
 
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
 
@Entity
@Table(name = "historial_clinico")
public class HistorialClinico {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial")
    private Long idHistorial;
 
    @ManyToOne
    @JoinColumn(name = "id_mascota", nullable = false)
    private Mascota mascota;
 
    @ManyToOne
    @JoinColumn(name = "id_veterinario", nullable = false)
    private Veterinario veterinario;
    
    @Column(name = "fecha_consulta")
    private LocalDate fechaConsulta;
    @Column(name = "motivo_consulta")
    private String motivoConsulta;
    private String diagnostico;
    private String observaciones;
    private Double peso;
    private Double temperatura;
    @OneToMany(mappedBy = "historialClinico", cascade = CascadeType.ALL)
    private List<Tratamiento> tratamientos;
 
 
    // getters y setters
 
    public Long getIdHistorial() {
        return idHistorial;
    }
 
    public void setIdHistorial(Long idHistorial) {
        this.idHistorial = idHistorial;
    }
 
    public Mascota getMascota() {
        return mascota;
    }
 
    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }
 
    public Veterinario getVeterinario() {
        return veterinario;
    }
 
    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }
 
    public LocalDate getFechaConsulta() {
        return fechaConsulta;
    }
 
    public void setFechaConsulta(LocalDate fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }
 
    public String getMotivoConsulta() {
        return motivoConsulta;
    }
 
    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }
 
    public String getDiagnostico() {
        return diagnostico;
    }
 
    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
 
    public String getObservaciones() {
        return observaciones;
    }
 
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
 
    public Double getPeso() {
        return peso;
    }
 
    public void setPeso(Double peso) {
        this.peso = peso;
    }
 
    public Double getTemperatura() {
        return temperatura;
    }
 
    public void setTemperatura(Double temperatura) {
        this.temperatura = temperatura;
    }
 
    public List<Tratamiento> getTratamientos() {
        return tratamientos;
    }
 
    public void setTratamientos(List<Tratamiento> tratamientos) {
        this.tratamientos = tratamientos;
    }

}