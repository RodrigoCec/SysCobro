package com.mycompany.services;

import com.mycompany.models.PagoMensual;
import com.mycompany.models.Usuario;
import com.mycompany.database.DatabaseConnection;
import javafx.collections.ObservableList;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PagoService {
    public List<PagoMensual> cargarPagosPorUsuario(int usuarioId) {
        List<PagoMensual> pagos = new ArrayList<>();
        String sql = "SELECT periodo_id, monto, fecha_pago FROM pagos WHERE usuario_id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    pagos.add(new PagoMensual(
                        rs.getInt("monto"),
                        rs.getInt("periodo_id")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pagos;
    }
    
    public void cargarPagosPorUsuario(ObservableList<Usuario> usuarios) {
        String query = "SELECT usuario_id, periodo_id, monto FROM pagos WHERE periodo_id BETWEEN 1 AND 12";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                int usuarioId = rs.getInt("usuario_id");
                int periodoId = rs.getInt("periodo_id");
                int monto = rs.getInt("monto");
                
                usuarios.stream()
                    .filter(u -> u.getUsuarioId() == usuarioId)
                    .findFirst()
                    .ifPresent(usuario -> usuario.setPago(periodoId, monto));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void guardarPago(int usuarioId, int periodoId, int monto) {
        if (monto == 0) {
            eliminarPago(usuarioId, periodoId);
        } else {
            String query = """
                INSERT INTO pagos (usuario_id, periodo_id, fecha_pago, monto)
                VALUES (?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                fecha_pago = VALUES(fecha_pago),
                monto = VALUES(monto)
            """;
            try (Connection conn = DatabaseConnection.getInstance().getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, usuarioId);
                stmt.setInt(2, periodoId);
                stmt.setObject(3, LocalDateTime.now());
                stmt.setInt(4, monto);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void eliminarPago(int usuarioId, int periodoId) {
        String query = "DELETE FROM pagos WHERE usuario_id = ? AND periodo_id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, usuarioId);
            stmt.setInt(2, periodoId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
} 