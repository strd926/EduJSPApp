package com.darwinruiz.edujspapp.repositories;

import com.darwinruiz.edujspapp.models.Profesor;
import java.util.ArrayList;
import java.util.List;

public class ProfesorRepositorio {
    private static final List<Profesor> profesores = new ArrayList<>();
    private static int secuenciaId = 1;

    public List<Profesor> findAll() {
        return new ArrayList<>(profesores);
    }

    public void agregar (Profesor profesor) {
        profesor.setId(secuenciaId++);
        profesores.add(profesor);
    }

    public Profesor buscarPorId(int id) {
        return profesores.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void actualizar(Profesor profesor) {
        Profesor existente = buscarPorId(profesor.getId());
        if (existente != null) {
            existente.setNombre(profesor.getNombre());
            existente.setEmail(profesor.getEmail());
            existente.setGenero(profesor.getGenero());
            existente.setTiempoCompleto(profesor.isTiempoCompleto());
            existente.setEspecialidad(profesor.getEspecialidad());
            existente.setCursosAsignados(profesor.getCursosAsignados());
            existente.setObservaciones(profesor.getObservaciones());
            existente.setFechaIngreso(profesor.getFechaIngreso());
        }
    }

    public void delete(int id) {
        profesores.removeIf(p -> p.getId() == id);
    }
}