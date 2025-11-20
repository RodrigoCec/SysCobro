package com.mycompany.services;

import com.mycompany.models.Usuario;
import com.mycompany.database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioService {
    public List<Usuario> cargarUsuariosActivos() {
        List<Usuario> usuarios = new ArrayList<>();
        String query = "SELECT usuario_id, nombre, apellidoPaterno, apellidoMaterno, sector, identificador FROM usuarios WHERE estado = 1";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                usuarios.add(new Usuario(
                    rs.getInt("usuario_id"),
                    rs.getString("identificador"),
                    rs.getString("nombre"),
                    rs.getString("apellidoPaterno"),
                    rs.getString("apellidoMaterno"),
                    rs.getString("sector"),
                    true
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }
    public List<Usuario> cargarTodosUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String query = "SELECT usuario_id, nombre, apellidoPaterno, apellidoMaterno, sector, estado, identificador FROM usuarios";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                usuarios.add(new Usuario(
                    rs.getInt("usuario_id"),
                    rs.getString("identificador"),
                    rs.getString("nombre"),
                    rs.getString("apellidoPaterno"),
                    rs.getString("apellidoMaterno"),
                    rs.getString("sector"),
                    rs.getInt("estado") == 1
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }
} 