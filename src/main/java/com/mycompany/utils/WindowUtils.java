package com.mycompany.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class WindowUtils {
    public static void abrirVentana(String fxml, String titulo, double width, double height) {
        try {
            FXMLLoader loader = new FXMLLoader(WindowUtils.class.getResource(fxml));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root, width, height));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error al abrir ventana: " + fxml);
            e.printStackTrace();
        }
    }
} 