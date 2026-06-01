package com.compensar.veterinaria.service;

import com.compensar.veterinaria.dao.MedicamentoDAO;
import com.compensar.veterinaria.model.entity.Medicamento;
import com.compensar.veterinaria.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class MedicamentoService {

    public void crear(Medicamento medicamento) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new MedicamentoDAO(em).crear(medicamento);
        } finally {
            em.close();
        }
    }

    public Medicamento buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new MedicamentoDAO(em).buscarPorId(id);
        } finally {
            em.close();
        }
    }

    public List<Medicamento> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new MedicamentoDAO(em).listarTodos();
        } finally {
            em.close();
        }
    }

    public void actualizar(Medicamento medicamento) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new MedicamentoDAO(em).actualizar(medicamento);
        } finally {
            em.close();
        }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new MedicamentoDAO(em).eliminar(id);
        } finally {
            em.close();
        }
    }
}