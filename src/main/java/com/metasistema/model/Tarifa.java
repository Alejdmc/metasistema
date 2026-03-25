package com.metasistema.model;

import com.metasistema.model.enums.TipoCalculo;

public class Tarifa {

    private int id;
    private String nombre;
    private double valorPorHora;
    private double valorFijo;
    private TipoCalculo tipoCalculo;

    public Tarifa(int id, String nombre, double valorPorHora,
                  double valorFijo, TipoCalculo tipoCalculo) {
        this.id = id;
        this.nombre = nombre;
        this.valorPorHora = valorPorHora;
        this.valorFijo = valorFijo;
        this.tipoCalculo = tipoCalculo;
    }

    public double calcular(double horas) {
        if(tipoCalculo == TipoCalculo.FIJO) {
            return valorFijo;
        } else {
            return horas * valorPorHora;
        }
    }
}