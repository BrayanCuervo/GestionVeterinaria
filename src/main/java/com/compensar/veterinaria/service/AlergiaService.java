package com.compensar.veterinaria.service;

import com.compensar.veterinaria.dao.AlergiaDAO;
import com.compensar.veterinaria.model.entity.Alergia;
import com.compensar.veterinaria.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class AlergiaService {

    public void crear(Alergia alergia) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new AlergiaDAO(em).crear(alergia);
        } finally {
            em.close();
        }
    }

    public Alergia buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new AlergiaDAO(em).buscarPorId(id);
        } finally {
            em.close();
        }
    }

    public List<Alergia> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new AlergiaDAO(em).listarTodos();
        } finally {
            em.close();
        }
    }

    public void actualizar(Alergia alergia) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new AlergiaDAO(em).actualizar(alergia);
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new AlergiaDAO(em).eliminar(id);
        } finally {
            em.close();
        }
    }
}