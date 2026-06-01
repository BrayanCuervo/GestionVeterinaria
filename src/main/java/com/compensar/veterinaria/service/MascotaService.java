/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.compensar.veterinaria.service;

import com.compensar.veterinaria.dao.MascotaDAO;
import com.compensar.veterinaria.model.entity.Mascota;
import com.compensar.veterinaria.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class MascotaService {
    
    public void crear(Mascota mascota) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new MascotaDAO(em).crear(mascota);
        } finally {
            em.close();
        }
    }
    public Mascota buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new MascotaDAO(em).buscarPorId(id);
        } finally {
            em.close();
        }
    }
    public List<Mascota> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new MascotaDAO(em).listarTodos();
        } finally {
            em.close();
        }
    }
    public List<Mascota> listarPorPropietario(Long idPropietario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return new MascotaDAO(em).buscarPorPropietario(idPropietario);
        } finally {
            em.close();
        }
    }
    public void actualizar(Mascota mascota) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new MascotaDAO(em).actualizar(mascota);
        } finally {
            em.close();
        }
    }
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            new MascotaDAO(em).eliminar(id);
        } finally {
            em.close();
        }
    }
}
