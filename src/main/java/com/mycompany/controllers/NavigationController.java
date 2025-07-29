package com.mycompany.controllers;

import com.mycompany.utils.WindowUtils;
import com.mycompany.preConfig.windowResolution;

public class NavigationController {
    public static void abrirVentanaUsuarios() {
        windowResolution windowConfig = new windowResolution();
        WindowUtils.abrirVentana("/views/usuariosView.fxml", "Gestión de Usuarios", windowConfig.setWindowWidth(), windowConfig.setWindowHeigth());
    }
    public static void abrirVentanaTotales() {
        windowResolution windowConfig = new windowResolution();
        WindowUtils.abrirVentana("/views/totalesView.fxml", "Totales por mes", windowConfig.setWindowWidth(), windowConfig.setWindowHeigth());
    }
    public static void abrirVentanaSuma() {
        windowResolution windowConfig = new windowResolution();
        WindowUtils.abrirVentana("/views/sumaView.fxml", "Calculadora de Suma", windowConfig.setWindowWidth(), windowConfig.setWindowHeigth());
    }
} 