package com.proyectoFinal.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class DashboardController {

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
    private Label lblActividades;

    @FXML
    private Label lblPermisos;

    @FXML
    private Label lblUsuariosActivos;

    @FXML
    private TableView<?> tblActividades;

}
