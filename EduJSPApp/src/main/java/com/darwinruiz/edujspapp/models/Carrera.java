package com.darwinruiz.edujspapp.models;

import java.util.List;

public class Carrera {
    private int id;
    private String nombre;
    private String codigo;
    private String facultad;
    private String nivel;
    private String modalidad; // Changed to String
    private boolean estado;
    private String descripcion;

    public Carrera() {}

    public Carrera(int id, String nombre, String codigo, String facultad, String nivel, String modalidad,
                   boolean estado, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.facultad = facultad;
        this.nivel = nivel;
        this.modalidad = modalidad;
        this.estado = estado;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}