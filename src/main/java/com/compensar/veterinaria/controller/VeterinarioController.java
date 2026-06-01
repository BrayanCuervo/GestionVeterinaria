package com.compensar.veterinaria.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.compensar.veterinaria.model.entity.Veterinario;
import com.compensar.veterinaria.service.VeterinarioService;
import com.compensar.veterinaria.util.MapperUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/veterinarios")
public class VeterinarioController extends HttpServlet {

    private final VeterinarioService service = new VeterinarioService();
    private final ObjectMapper mapper = MapperUtil.get();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        List<Veterinario> veterinarios = service.listarTodos();
        mapper.writeValue(resp.getWriter(), veterinarios);
    }
}

