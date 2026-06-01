
package com.compensar.veterinaria.service;

import com.compensar.veterinaria.DTO.UsuarioDTO;
import com.compensar.veterinaria.dao.UsuarioDAO;
import com.compensar.veterinaria.model.entity.Usuario;
import com.compensar.veterinaria.util.JPAUtil;
import com.compensar.veterinaria.util.PasswordUtil;
import jakarta.persistence.EntityManager;

import java.util.Set;
import java.util.stream.Collectors;

public class AuthService {
    public UsuarioDTO login(String username, String passwordPlano) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            UsuarioDAO dao = new UsuarioDAO(em);
            Usuario usuario = dao.buscarPorUsername(username);

            if (usuario == null) return null;
            System.out.println("USER: " + username);
            System.out.println("PASS: " + passwordPlano);
            System.out.println("HASH BD: " + usuario.getPasswordHash());
            System.out.println("RESULTADO: " + PasswordUtil.verificar(passwordPlano, usuario.getPasswordHash()));
            if (!usuario.getEstado()) return null;

            if (!PasswordUtil.verificar(passwordPlano, usuario.getPasswordHash())) {
                return null;
            }

            Set<String> roles = usuario.getRoles()
                    .stream()
                    .map(ur -> ur.getRol().getNombre())
                    .collect(Collectors.toSet());

            return new UsuarioDTO(
                    usuario.getIdUsuario(),
                    usuario.getUsername(),
                    roles
            );

        } finally {
            em.close();
        }
       
    }
    
}
