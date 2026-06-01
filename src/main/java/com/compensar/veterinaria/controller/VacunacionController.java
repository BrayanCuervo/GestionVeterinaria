package com.compensar.veterinaria.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.compensar.veterinaria.model.entity.Vacunacion;
import com.compensar.veterinaria.service.VacunacionService;
import com.compensar.veterinaria.util.MapperUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/vacunaciones")
public class VacunacionController extends HttpServlet {

    private final VacunacionService service = new VacunacionService();
    private final ObjectMapper mapper = MapperUtil.get();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");

        String id = req.getParameter("id");

        if (id != null) {
            Vacunacion vacunacion = service.buscarPorId(Long.parseLong(id));
            mapper.writeValue(resp.getWriter(), vacunacion);
        } else {
            List<Vacunacion> lista = service.listarTodos();
            mapper.writeValue(resp.getWriter(), lista);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Vacunacion vacunacion = mapper.readValue(req.getInputStream(), Vacunacion.class);
        service.crear(vacunacion);
        resp.setStatus(HttpServletResponse.SC_CREATED);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Vacunacion vacunacion = mapper.readValue(req.getInputStream(), Vacunacion.class);
        service.actualizar(vacunacion);
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        service.eliminar(Long.parseLong(id));
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}