
package com.compensar.veterinaria.dao;


import com.compensar.veterinaria.model.entity.Mascota;
import jakarta.persistence.EntityManager;
import java.util.List;

public class MascotaDAO extends GenericDAO<Mascota, Long> {

    public MascotaDAO(EntityManager em) {
        super(em, Mascota.class);
    }

    public List<Mascota> buscarPorPropietario(Long idPropietario) {
        return em.createQuery(
                "SELECT m FROM Mascota m WHERE m.propietario.idPropietario = :id",
                Mascota.class
        )
        .setParameter("id", idPropietario)
        .getResultList();
    }
}
