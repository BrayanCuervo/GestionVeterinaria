package com.compensar.veterinaria.service;

import com.compensar.veterinaria.dao.VacunaDAO;
import com.compensar.veterinaria.model.entity.Vacuna;
import com.compensar.veterinaria.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class VacunaService {

    public void crear(Vacuna vacuna) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new VacunaDAO(em).crear(vacuna);
        } finally {
            em.close();
        }
    }

    public Vacuna buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new VacunaDAO(em).buscarPorId(id);
        } finally {
            em.close();
        }
    }

    public List<Vacuna> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new VacunaDAO(em).listarTodos();
        } finally {
            em.close();
        }
    }

    public void actualizar(Vacuna vacuna) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new VacunaDAO(em).actualizar(vacuna);
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new VacunaDAO(em).eliminar(id);
        } finally {
            em.close();
        }
    }
}