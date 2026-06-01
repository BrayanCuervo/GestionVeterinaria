package com.compensar.veterinaria.service;

import com.compensar.veterinaria.dao.HistorialClinicoDAO;
import com.compensar.veterinaria.model.entity.HistorialClinico;
import com.compensar.veterinaria.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class HistorialClinicoService {

    public void crear(HistorialClinico historial) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new HistorialClinicoDAO(em).crear(historial);
        } finally {
            em.close();
        }
    }

    public HistorialClinico buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new HistorialClinicoDAO(em).buscarPorId(id);
        } finally {
            em.close();
        }
    }

    public List<HistorialClinico> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new HistorialClinicoDAO(em).listarTodos();
        } finally {
            em.close();
        }
    }

    public void actualizar(HistorialClinico historial) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new HistorialClinicoDAO(em).actualizar(historial);
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new HistorialClinicoDAO(em).eliminar(id);
        } finally {
            em.close();
        }
    }
}