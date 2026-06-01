package com.compensar.veterinaria.dao;
 
import com.compensar.veterinaria.model.entity.Vacunacion;
import jakarta.persistence.EntityManager;
 
 
public class VacunacionDAO extends GenericDAO<Vacunacion, Long>{
    public VacunacionDAO(EntityManager em) {
 
        super(em, Vacunacion.class);
 
    }
}
