package com.compensar.veterinaria.dao;

import com.compensar.veterinaria.model.entity.Propietario;
import jakarta.persistence.EntityManager;

public class PropietarioDAO extends GenericDAO<Propietario, Long> {

    public PropietarioDAO(EntityManager em) {
        super(em, Propietario.class);
    }
}
