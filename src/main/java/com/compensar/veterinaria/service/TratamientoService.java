package com.compensar.veterinaria.service;

import com.compensar.veterinaria.dao.TratamientoDAO;
import com.compensar.veterinaria.model.entity.Tratamiento;
import com.compensar.veterinaria.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class TratamientoService {

    public void crear(Tratamiento tratamiento) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new TratamientoDAO(em).crear(tratamiento);
        } finally {
            em.close();
        }
    }

    public Tratamiento buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new TratamientoDAO(em).buscarPorId(id);
        } finally {
            em.close();
        }
    }

    public List<Tratamiento> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new TratamientoDAO(em).listarTodos();
        } finally {
            em.close();
        }
    }

    public void actualizar(Tratamiento tratamiento) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new TratamientoDAO(em).actualizar(tratamiento);
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new TratamientoDAO(em).eliminar(id);
        } finally {
            em.close();
        }
    }
}