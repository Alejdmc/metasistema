package com.metasistema.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    private void irTransaccion() throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/metasistema/ui/transaccion.fxml"));

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Gestión de Transacciones");
        stage.show();
    }

    @FXML
    private void salir() {
        System.exit(0);
    }
}