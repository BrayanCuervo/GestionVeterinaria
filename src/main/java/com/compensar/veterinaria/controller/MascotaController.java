package com.compensar.veterinaria.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.compensar.veterinaria.model.entity.Mascota;
import com.compensar.veterinaria.service.MascotaService;
import com.compensar.veterinaria.util.MapperUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/mascotas/*")
public class MascotaController extends HttpServlet {

    private final MascotaService service = new MascotaService();
    private final ObjectMapper mapper = MapperUtil.get();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        List<Mascota> mascotas = service.listarTodos();
        mapper.writeValue(resp.getWriter(), mascotas);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        Mascota mascota = mapper.readValue(req.getInputStream(), Mascota.class);
        service.crear(mascota);
        resp.setStatus(HttpServletResponse.SC_CREATED);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        // Obtener ID del path: /api/mascotas/5
        String pathInfo = req.getPathInfo(); // "/5"
        Long id = Long.parseLong(pathInfo.substring(1));
        Mascota mascota = mapper.readValue(req.getInputStream(), Mascota.class);
        mascota.setIdMascota(id);
        service.actualizar(mascota);
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // Obtener ID del path: /api/mascotas/5
        String pathInfo = req.getPathInfo(); // "/5"
        Long id = Long.parseLong(pathInfo.substring(1));
        service.eliminar(id);
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}