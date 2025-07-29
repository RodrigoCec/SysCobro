package com.mycompany.controlls;

import com.mycompany.models.Usuario;
import com.mycompany.database.DatabaseConnection;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioFormController {
    @FXML private TextField identificadorField;
    @FXML private TextField nombreField;
    @FXML private TextField apellidoPaternoField;
    @FXML private TextField apellidoMaternoField;
    @FXML private TextField sectorField;

    private Usuario usuario;
    private boolean esNuevo = true;
    private UsuariosViewController usuariosViewController;

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        this.esNuevo = false;
        cargarDatosUsuario();
    }

    public void setUsuariosViewController(UsuariosViewController controller) {
        this.usuariosViewController = controller;
    }

    private void cargarDatosUsuario() {
        if (usuario != null) {
            identificadorField.setText(usuario.getIdentificador());
            nombreField.setText(usuario.getNombre());
            apellidoPaternoField.setText(usuario.getApellidoPaterno());
            apellidoMaternoField.setText(usuario.getApellidoMaterno());
            sectorField.setText(usuario.getSector());
        }
    }

    @FXML
    private void onGuardar(ActionEvent event) {
        String identificador = identificadorField.getText().trim();
        String nombre = nombreField.getText().trim();
        String apellidoPaterno = apellidoPaternoField.getText().trim();
        String apellidoMaterno = apellidoMaternoField.getText().trim();
        String sector = sectorField.getText().trim();

        if (identificador.isEmpty() || nombre.isEmpty() || apellidoPaterno.isEmpty()) {
            // Mostrar error
            return;
        }

        try {
            if (esNuevo) {
                insertarUsuario(identificador, nombre, apellidoPaterno, apellidoMaterno, sector);
            } else {
                actualizarUsuario(identificador, nombre, apellidoPaterno, apellidoMaterno, sector);
            }
            
            if (usuariosViewController != null) {
                usuariosViewController.cargarUsuarios();
            }
            
            cerrarVentana();
        } catch (SQLException e) {
            e.printStackTrace();
            // Mostrar error
        }
    }

    private void insertarUsuario(String identificador, String nombre, String apellidoPaterno, 
                               String apellidoMaterno, String sector) throws SQLException {
        String sql = "INSERT INTO usuarios (identificador, nombre, apellidoPaterno, apellidoMaterno, sector, estado) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = com.mycompany.database.DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, identificador);
            stmt.setString(2, nombre);
            stmt.setString(3, apellidoPaterno);
            stmt.setString(4, apellidoMaterno);
            stmt.setString(5, sector);
            stmt.setInt(6, 1); // Estado activo por defecto
            stmt.executeUpdate();
        }
    }

    private void actualizarUsuario(String identificador, String nombre, String apellidoPaterno, 
                                 String apellidoMaterno, String sector) throws SQLException {
        String sql = "UPDATE usuarios SET identificador = ?, nombre = ?, apellidoPaterno = ?, " +
                    "apellidoMaterno = ?, sector = ? WHERE usuario_id = ?";
        
        try (Connection conn = com.mycompany.database.DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, identificador);
            stmt.setString(2, nombre);
            stmt.setString(3, apellidoPaterno);
            stmt.setString(4, apellidoMaterno);
            stmt.setString(5, sector);
            stmt.setInt(6, usuario.getUsuarioId());
            stmt.executeUpdate();
        }
    }

    @FXML
    private void onCancelar(ActionEvent event) {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) identificadorField.getScene().getWindow();
        stage.close();
    }
} 