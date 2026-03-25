package com.metasistema.model;

public class Tercero {

    private int id;
    private String nombre;
    private String documento;
    private String telefono;
    private boolean activo;

    public Tercero(int id, String nombre, String documento, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.activo = true;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return nombre;
    }
}
