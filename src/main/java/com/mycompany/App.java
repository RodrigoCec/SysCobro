package com.mycompany;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


import com.mycompany.preConfig.windowResolution;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    windowResolution screenSize = new windowResolution();
    
    
    double widht = screenSize.setWindowWidth();
    double heigth = screenSize.setWindowHeigth();

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("mainView"), 640, 480);
        stage.setScene(scene);
        stage.show();
        stage.setX(40); //esto se debe atuomatizar ya que debe depender de la resolucion y no de valores fijos xd
        stage.setY(40);
        stage.setWidth(widht);
        stage.setHeight(heigth);
        
        
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/views/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}