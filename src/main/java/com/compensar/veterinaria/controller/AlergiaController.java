package com.compensar.veterinaria.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.compensar.veterinaria.model.entity.Alergia;
import com.compensar.veterinaria.service.AlergiaService;
import com.compensar.veterinaria.util.MapperUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/alergias")
public class AlergiaController extends HttpServlet {

    private final AlergiaService service = new AlergiaService();
    private final ObjectMapper mapper = MapperUtil.get();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");

        String id = req.getParameter("id");

        if (id != null) {
            Alergia alergia = service.buscarPorId(Long.parseLong(id));
            mapper.writeValue(resp.getWriter(), alergia);
        } else {
            List<Alergia> lista = service.listarTodos();
            mapper.writeValue(resp.getWriter(), lista);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Alergia alergia = mapper.readValue(req.getInputStream(), Alergia.class);
        service.crear(alergia);
        resp.setStatus(HttpServletResponse.SC_CREATED);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Alergia alergia = mapper.readValue(req.getInputStream(), Alergia.class);
        service.actualizar(alergia);
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        service.eliminar(Long.parseLong(id));
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}