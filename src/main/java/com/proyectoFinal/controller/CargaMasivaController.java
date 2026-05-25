package com.proyectoFinal.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class CargaMasivaController {

    @FXML
    private Button btnCancelar;

    @FXML
    private Button btnImportar;

    @FXML
    private Button btnSeleccionar;

    @FXML
    private Button btnValidar;

    @FXML
    private TableColumn<?, ?> colCargo;

    @FXML
    private TableColumn<?, ?> colCorreo;

    @FXML
    private TableColumn<?, ?> colDepartamento;

    @FXML
    private TableColumn<?, ?> colNombre;

    @FXML
    private TableColumn<?, ?> colUsuario;

    @FXML
    private Label lblArchivo;

    @FXML
    private Label lblCreados;

    @FXML
    private Label lblErrores;

    @FXML
    private Label lblValidos;

    @FXML
    private TableView<?> tblPreview;

    @FXML
    void onCancelar(ActionEvent event) {

    }

    @FXML
    void onImportarUsuarios(ActionEvent event) {

    }

    @FXML
    void onSeleccionarArchivo(ActionEvent event) {

    }

    @FXML
    void onValidarArchivo(ActionEvent event) {

    }

}
