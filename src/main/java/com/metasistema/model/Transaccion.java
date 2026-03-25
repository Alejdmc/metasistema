package com.metasistema.model;

import com.metasistema.model.enums.EstadoTransaccion;

import java.time.Duration;
import java.time.LocalDateTime;

public class Transaccion {

    private int id;
    private Tercero tercero;
    private Recurso recurso;

    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;

    private double valorCalculado;
    private EstadoTransaccion estado;

    public Transaccion(int id, Tercero tercero, Recurso recurso) {

        if(!recurso.estaDisponible()){
            throw new RuntimeException("El recurso no está disponible");
        }

        this.id = id;
        this.tercero = tercero;
        this.recurso = recurso;
        this.fechaInicio = LocalDateTime.now();
        this.estado = EstadoTransaccion.ABIERTA;

        recurso.ocupar();
    }

    public void cerrar() {

        if(estado == EstadoTransaccion.CERRADA){
            throw new RuntimeException("La transacción ya está cerrada");
        }

        this.fechaFin = LocalDateTime.now();

        long minutos = Duration.between(fechaInicio, fechaFin).toMinutes();
        double horas = Math.max(1, minutos / 60.0);

        valorCalculado = recurso.getTarifa().calcular(horas);

        estado = EstadoTransaccion.CERRADA;

        recurso.liberar();
    }
    public int getId() { return id; }
    public double getValorCalculado() {
        return valorCalculado;
    }

    public EstadoTransaccion getEstado() {
        return estado;
    }
}