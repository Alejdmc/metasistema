package com.metasistema.controller;

import com.metasistema.model.Transaccion;
import com.metasistema.model.Tercero;
import com.metasistema.model.Recurso;
import com.metasistema.repository.DataStore;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;

public class TransaccionController
{
    @FXML
    private ComboBox<Tercero> comboTercero;

    @FXML
    private ComboBox<Recurso> comboRecurso;

    @FXML
    private TableView<Transaccion> tablaTransacciones;
    @FXML
    public void initialize() {

        comboTercero.setItems(FXCollections.observableArrayList(DataStore.terceros));
        comboRecurso.setItems(FXCollections.observableArrayList(DataStore.recursos));

        tablaTransacciones.setItems(
                FXCollections.observableArrayList(DataStore.transacciones)
        );
    }

    @FXML
    private void abrirTransaccion() {
        Transaccion t = new Transaccion(1,
                comboTercero.getValue(),
                comboRecurso.getValue());

        DataStore.transacciones.add(t);
        tablaTransacciones.refresh();
    }

    @FXML
    private void cerrarTransaccion() {
        Transaccion t = tablaTransacciones.getSelectionModel().getSelectedItem();
        t.cerrar();
        tablaTransacciones.refresh();
    }
}
