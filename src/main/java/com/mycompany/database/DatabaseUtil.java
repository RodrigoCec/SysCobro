package com.mycompany.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class DatabaseUtil {
    
    /**
     * Ejecuta una consulta SELECT y procesa los resultados con un callback
     * @param query La consulta SQL
     * @param params Los parámetros para la consulta
     * @param processor El callback para procesar cada fila del resultado
     * @throws SQLException Si ocurre un error en la base de datos
     */
    public static void executeQuery(String query, Object[] params, ResultSetProcessor processor) throws SQLException {
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            // Establecer parámetros si existen
            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    stmt.setObject(i + 1, params[i]);
                }
            }
            
            // Ejecutar y procesar resultados
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    processor.process(rs);
                }
            }
        } catch (SQLException e) {
            showError("Error en la consulta", e.getMessage());
            throw e;
        }
    }
    
    /**
     * Ejecuta una consulta INSERT, UPDATE o DELETE
     * @param query La consulta SQL
     * @param params Los parámetros para la consulta
     * @return El número de filas afectadas
     * @throws SQLException Si ocurre un error en la base de datos
     */
    public static int executeUpdate(String query, Object[] params) throws SQLException {
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            // Establecer parámetros si existen
            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    stmt.setObject(i + 1, params[i]);
                }
            }
            
            // Ejecutar la actualización
            return stmt.executeUpdate();
        } catch (SQLException e) {
            showError("Error en la actualización", e.getMessage());
            throw e;
        }
    }
    
    /**
     * Verifica si la conexión a la base de datos está funcionando
     * @return true si la conexión es exitosa, false en caso contrario
     */
    public static boolean testConnection() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            showError("Error de conexión", "No se pudo conectar a la base de datos: " + e.getMessage());
            return false;
        }
    }
    
    private static void showError(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error de Base de Datos");
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Interfaz funcional para procesar resultados de consultas
     */
    @FunctionalInterface
    public interface ResultSetProcessor {
        void process(ResultSet rs) throws SQLException;
    }
} 