package com.darwinruiz.edujspapp.services;

import com.darwinruiz.edujspapp.models.Carrera;
import com.darwinruiz.edujspapp.repositories.CarrerasRepositorio;
import java.util.List;

public class CarrerasService {
    private final CarrerasRepositorio carrerasRepositorio;

    public CarrerasService() {
        this.carrerasRepositorio = new CarrerasRepositorio();
    }

    public List<Carrera> obtenerTodos() {
        return carrerasRepositorio.findAll();
    }

    public void registrar(Carrera carrera) {
        carrerasRepositorio.agregar(carrera);
    }

    public Carrera buscarPorId(int id) {
        return carrerasRepositorio.buscarPorId(id);
    }

    public void actualizar(Carrera carrera) {
        carrerasRepositorio.actualizar(carrera);
    }

    public void eliminar(int id) {
        carrerasRepositorio.delete(id);
    }
}