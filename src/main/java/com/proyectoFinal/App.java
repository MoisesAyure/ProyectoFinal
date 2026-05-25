package com.proyectoFinal;

import java.io.IOException;

import atlantafx.base.theme.PrimerDark;
import atlantafx.base.theme.PrimerLight;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    public static void main(String[] args) throws Exception {
        launch(args);
    }

    @Override
    public void start(Stage sta) throws IOException {
        Application.setUserAgentStylesheet(
    new PrimerDark().getUserAgentStylesheet()
);
        Parent pad = (new FXMLLoader(getClass().getResource("/view/Main.fxml"))).load();

        Scene esc = new Scene(pad);
        sta.setScene(esc);
        sta.show();
    }

}