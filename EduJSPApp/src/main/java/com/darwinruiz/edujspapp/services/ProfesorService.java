package com.darwinruiz.edujspapp.services;

import com.darwinruiz.edujspapp.models.Profesor;
import com.darwinruiz.edujspapp.repositories.ProfesorRepositorio;
import java.util.List;

public class ProfesorService {
    private final ProfesorRepositorio profesorRepositorio;

    public ProfesorService() {
        this.profesorRepositorio = new ProfesorRepositorio();
    }

    public List<Profesor> obtenerTodos() {
        return profesorRepositorio.findAll();
    }

    public void registrar(Profesor profesor) {
        profesorRepositorio.agregar(profesor);
    }

    public Profesor buscarPorId(int id) {
        return profesorRepositorio.buscarPorId(id);
    }

    public void actualizar(Profesor profesor) {
        profesorRepositorio.actualizar(profesor);
    }

    public void eliminar(int id) {
        profesorRepositorio.delete(id);
    }
}