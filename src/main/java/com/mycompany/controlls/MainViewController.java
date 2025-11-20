package com.mycompany.controlls;

import com.mycompany.controllers.NavigationController;
import com.mycompany.controllers.UsuarioTableController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;

public class MainViewController implements Initializable {

    // Referencias FXML para la tabla y controles
    @FXML private TableView usuariosTable;
    @FXML private TableColumn identificadorColumn;
    @FXML private TableColumn nombreColumn;
    @FXML private TableColumn apellidoPaternoColumn;
    @FXML private TableColumn apellidoMaternoColumn;
    @FXML private TableColumn sectorColumn;
    @FXML private TableColumn totalColumn;
    
    @FXML private TextField busquedaTextField;
    @FXML private ComboBox<String> filtroEstadoPagoComboBox;
    
    // Columnas de pagos mensuales
    @FXML private TableColumn enero2025Column;
    @FXML private TableColumn febrero2025Column;
    @FXML private TableColumn marzo2025Column;
    @FXML private TableColumn abril2025Column;
    @FXML private TableColumn mayo2025Column;
    @FXML private TableColumn junio2025Column;
    @FXML private TableColumn julio2025Column;
    @FXML private TableColumn agosto2025Column;
    @FXML private TableColumn septiembre2025Column;
    @FXML private TableColumn octubre2025Column;
    @FXML private TableColumn noviembre2025Column;
    @FXML private TableColumn diciembre2025Column;
    
    // Controlador de la tabla de usuarios
    private UsuarioTableController usuarioTableController;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Inicializar el controlador de la tabla
        usuarioTableController = new UsuarioTableController();
        
        // Configurar las referencias FXML en el controlador
        configurarReferenciasFXML();
        
        // Inicializar el controlador de la tabla
        usuarioTableController.initialize();
    }
    
    private void configurarReferenciasFXML() {
        // Asignar las referencias FXML al controlador de la tabla
        usuarioTableController.usuariosTable = usuariosTable;
        usuarioTableController.identificadorColumn = identificadorColumn;
        usuarioTableController.nombreColumn = nombreColumn;
        usuarioTableController.apellidoPaternoColumn = apellidoPaternoColumn;
        usuarioTableController.apellidoMaternoColumn = apellidoMaternoColumn;
        usuarioTableController.sectorColumn = sectorColumn;
        usuarioTableController.totalColumn = totalColumn;
        
        usuarioTableController.busquedaTextField = busquedaTextField;
        usuarioTableController.filtroEstadoPagoComboBox = filtroEstadoPagoComboBox;
        
        // Columnas de pagos
        usuarioTableController.enero2025Column = enero2025Column;
        usuarioTableController.febrero2025Column = febrero2025Column;
        usuarioTableController.marzo2025Column = marzo2025Column;
        usuarioTableController.abril2025Column = abril2025Column;
        usuarioTableController.mayo2025Column = mayo2025Column;
        usuarioTableController.junio2025Column = junio2025Column;
        usuarioTableController.julio2025Column = julio2025Column;
        usuarioTableController.agosto2025Column = agosto2025Column;
        usuarioTableController.septiembre2025Column = septiembre2025Column;
        usuarioTableController.octubre2025Column = octubre2025Column;
        usuarioTableController.noviembre2025Column = noviembre2025Column;
        usuarioTableController.diciembre2025Column = diciembre2025Column;
    }

    @FXML
    private void openViewUser(ActionEvent event) {
        NavigationController.abrirVentanaUsuarios();
    }

    @FXML
    private void viewMultas(ActionEvent event) {
        NavigationController.abrirVentanaMultas();
    }
    
    @FXML
    private void abrirPuntoVenta(ActionEvent event) {
        NavigationController.abrirVentanaPuntoVenta();
    }
    
    @FXML
    private void abrirRegistrosPagos(ActionEvent event) {
        NavigationController.abrirVentanaRegistrosPagos();
    }
    
    @FXML
    private void viewTotales(ActionEvent event) {
        NavigationController.abrirVentanaTotales();
    }
    
    @FXML
    private void abrirSuma(ActionEvent event) {
        NavigationController.abrirVentanaSuma();
    }
    
    @FXML
    private void refrescarDatos(ActionEvent event) {
        if (usuarioTableController != null) {
            usuarioTableController.refrescarDatos();
        }
    }
}
