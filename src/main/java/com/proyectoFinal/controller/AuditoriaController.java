package com.proyectoFinal.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class AuditoriaController {

    @FXML
    private Button btnBuscar;

    @FXML
    private ComboBox<?> cmbAccion;

    @FXML
    private TableColumn<?, ?> colAccion;

    @FXML
    private TableColumn<?, ?> colDetalle;

    @FXML
    private TableColumn<?, ?> colFecha;

    @FXML
    private TableColumn<?, ?> colResultado;

    @FXML
    private TableColumn<?, ?> colUsuario;

    @FXML
    private DatePicker dpFechaFin;

    @FXML
    private DatePicker dpFechaInicio;

    @FXML
    private TableView<?> tblAuditoria;

    @FXML
    private TextField txtUsuario;

    @FXML
    void onBuscar(ActionEvent event) {

    }

}
