package com.mycompany.controlls;

import com.mycompany.database.DatabaseConnection;
import com.mycompany.models.Usuario;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

public class MainViewController implements Initializable {
    
    @FXML
    private TableView<Usuario> usuariosTable;
    
    @FXML
    private TableColumn<Usuario, String> nombreColumn;
    
    @FXML
    private TableColumn<Usuario, String> apellidoPaternoColumn;
    
    @FXML
    private TableColumn<Usuario, String> apellidoMaternoColumn;
    
    @FXML
    private TableColumn<Usuario, String> domicilioColumn;
    
    @FXML
    private TableColumn<Usuario, String> sectorColumn;
    
    private ObservableList<Usuario> usuarios = FXCollections.observableArrayList();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Configurar las columnas
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        apellidoPaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoPaterno"));
        apellidoMaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoMaterno"));
        domicilioColumn.setCellValueFactory(new PropertyValueFactory<>("domicilio"));
        sectorColumn.setCellValueFactory(new PropertyValueFactory<>("sector"));
        
        // Hacer las columnas editables
        usuariosTable.setEditable(true);
        nombreColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        apellidoPaternoColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        apellidoMaternoColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        domicilioColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        sectorColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        
        // Eventos de edición
        nombreColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setNombre(event.getNewValue());
            actualizarUsuario(usuario);
        });
        
        apellidoPaternoColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setApellidoPaterno(event.getNewValue());
            actualizarUsuario(usuario);
        });
        
        apellidoMaternoColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setApellidoMaterno(event.getNewValue());
            actualizarUsuario(usuario);
        });
        
        domicilioColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setDomicilio(event.getNewValue());
            actualizarUsuario(usuario);
        });
        
        sectorColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setSector(event.getNewValue());
            actualizarUsuario(usuario);
        });
        
        // Vincular la tabla con los datos
        usuariosTable.setItems(usuarios);
        
        // Cargar datos
        cargarUsuarios();
    }
    
    private void cargarUsuarios() {
        String query = "SELECT nombre, apellidoPaterno, apellidoMaterno, domicilio, sector FROM usuarios";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            usuarios.clear();
            while (rs.next()) {
                usuarios.add(new Usuario(
                    rs.getString("nombre"),
                    rs.getString("apellidoPaterno"),
                    rs.getString("apellidoMaterno"),
                    rs.getString("domicilio"),
                    rs.getString("sector")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Aquí podrías mostrar un diálogo de error
        }
    }
    
    private void actualizarUsuario(Usuario usuario) {
        String query = """
            UPDATE usuarios 
            SET nombre = ?, 
                apellidoPaterno = ?, 
                apellidoMaterno = ?, 
                domicilio = ?, 
                sector = ? 
            WHERE nombre = ? AND apellidoPaterno = ? AND apellidoMaterno = ?
        """;
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getApellidoPaterno());
            stmt.setString(3, usuario.getApellidoMaterno());
            stmt.setString(4, usuario.getDomicilio());
            stmt.setString(5, usuario.getSector());
            // Condiciones WHERE usando los valores originales
            stmt.setString(6, usuario.getNombre());
            stmt.setString(7, usuario.getApellidoPaterno());
            stmt.setString(8, usuario.getApellidoMaterno());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            // Aquí podrías mostrar un diálogo de error
        }
    }
    
    @FXML
    private void abrirSuma() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/views/sumaView.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage = new Stage();
            stage.setTitle("Calculadora de Sumas");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
