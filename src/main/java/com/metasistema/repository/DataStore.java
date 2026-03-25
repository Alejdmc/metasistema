package com.metasistema.repository;


import com.metasistema.model.Tercero;
import com.metasistema.model.Recurso;
import com.metasistema.model.Transaccion;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Tercero> terceros = new ArrayList<>();
    public static List<Recurso> recursos = new ArrayList<>();
    public static List<Transaccion> transacciones = new ArrayList<>();
}