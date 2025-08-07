package com.darwinruiz.edujspapp.controllers;

import com.darwinruiz.edujspapp.models.Carrera;
import com.darwinruiz.edujspapp.services.CarrerasService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@WebServlet("/carreras")
public class CarrerasControlador extends HttpServlet {
    private final CarrerasService carrerasService = new CarrerasService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        String vista = null;

        try {

            switch (accion) {
                case "listar" -> {
                    request.setAttribute("carreras", carrerasService.obtenerTodos());
                    request.setAttribute("vista", "/views/carreras/carreras.jsp");
                }
                case "formulario" -> {
                    request.setAttribute("vista","/views/carreras/formulario_carreras.jsp");
                }
                case "editar" -> {
                    int id = Integer.parseInt(request.getParameter("id"));
                    Carrera carrera = carrerasService.buscarPorId(id);
                    request.setAttribute("carrera", carrera);
                    request.setAttribute("vista", "/views/carreras/formulario_carreras.jsp");
                }
                case "eliminar" -> {
                    int id = Integer.parseInt(request.getParameter("id"));
                    carrerasService.eliminar(id);
                    response.sendRedirect("carreras?accion=listar");
                    return;
                }
                default -> request.setAttribute("vista",  "/views/carreras/formulario_carreras.jsp");
            }

            request.getRequestDispatcher("plantilla.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error en procesar: " + e.getMessage());

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idTexto = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String codigo = request.getParameter("codigo");
        String facultad = request.getParameter("facultad");
        String nivel = request.getParameter("nivel");
        String modalidad = request.getParameter("modalidad");
        boolean activo = request.getParameter("activo") != null;
        String descripcion = request.getParameter("descripcion");

        Carrera carr = new Carrera(
                idTexto != null && !idTexto.isBlank() ? Integer.parseInt(idTexto) : 0,
                nombre,
                codigo,
                facultad,
                nivel,
                modalidad,
                activo,
                descripcion
        );

        try {
            if (idTexto == null || idTexto.isBlank()) {
                carrerasService.registrar(carr);
            } else {
                carrerasService.actualizar(carr);
            }
            response.sendRedirect("carreras?accion=listar");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al guardar carrera: " + e.getMessage());
        }
    }
}
