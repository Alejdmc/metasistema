package com.metasistema.model;

import com.metasistema.model.enums.EstadoRecurso;

public class Recurso {

    private int id;
    private String nombre;
    private EstadoRecurso estado;
    private Tarifa tarifa;

    public Recurso(int id, String nombre, Tarifa tarifa) {
        this.id = id;
        this.nombre = nombre;
        this.tarifa = tarifa;
        this.estado = EstadoRecurso.DISPONIBLE;
    }

    public boolean estaDisponible() {
        return estado == EstadoRecurso.DISPONIBLE;
    }

    public void ocupar() {
        estado = EstadoRecurso.OCUPADO;
    }

    public void liberar() {
        estado = EstadoRecurso.DISPONIBLE;
    }

    public Tarifa getTarifa() {
        return tarifa;
    }
    @Override
    public String toString() {
        return nombre + " (" + estado + ")";
    }
}