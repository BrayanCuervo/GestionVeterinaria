package com.compensar.veterinaria.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.compensar.veterinaria.model.entity.Vacuna;
import com.compensar.veterinaria.service.VacunaService;
import com.compensar.veterinaria.util.MapperUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/vacunas")
public class VacunaController extends HttpServlet {

    private final VacunaService service = new VacunaService();
    private final ObjectMapper mapper = MapperUtil.get();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");

        String id = req.getParameter("id");

        if (id != null) {
            Vacuna vacuna = service.buscarPorId(Long.parseLong(id));
            mapper.writeValue(resp.getWriter(), vacuna);
        } else {
            List<Vacuna> lista = service.listarTodos();
            mapper.writeValue(resp.getWriter(), lista);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Vacuna vacuna = mapper.readValue(req.getInputStream(), Vacuna.class);
        service.crear(vacuna);
        resp.setStatus(HttpServletResponse.SC_CREATED);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Vacuna vacuna = mapper.readValue(req.getInputStream(), Vacuna.class);
        service.actualizar(vacuna);
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        service.eliminar(Long.parseLong(id));
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}