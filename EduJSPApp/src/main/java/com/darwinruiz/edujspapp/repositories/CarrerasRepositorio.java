package com.darwinruiz.edujspapp.repositories;

import com.darwinruiz.edujspapp.models.Carrera;
import java.util.ArrayList;
import java.util.List;

public class CarrerasRepositorio {
    private static final List<Carrera> carreras = new ArrayList<>();
    private static int secuenciaId = 1;

    public List<Carrera> findAll() {
        return new ArrayList<>(carreras);
    }

    public void agregar(Carrera carrera) {
        carrera.setId(secuenciaId++);
        carreras.add(carrera);
    }

    public Carrera buscarPorId(int id) {
        return carreras.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void actualizar(Carrera carrera) {
        Carrera existente = buscarPorId(carrera.getId());
        if (existente != null) {
            existente.setNombre(carrera.getNombre());
            existente.setCodigo(carrera.getCodigo());
            existente.setFacultad(carrera.getFacultad());
            existente.setNivel(carrera.getNivel());
            existente.setModalidad(carrera.getModalidad());
            existente.setEstado(carrera.isEstado());
            existente.setDescripcion(carrera.getDescripcion());
        }
    }

    public void delete(int id) {
        carreras.removeIf(p -> p.getId() == id);
    }
}