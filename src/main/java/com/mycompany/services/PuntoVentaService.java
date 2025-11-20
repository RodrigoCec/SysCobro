package com.mycompany.services;

import com.mycompany.models.Usuario;
import com.mycompany.models.TransaccionPago;
import com.mycompany.database.DatabaseConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PuntoVentaService {
    
    /**
     * Verifica y crea las tablas necesarias si no existen
     */
    public void verificarTablas() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            // Verificar si existe la tabla periodos
            String checkPeriodos = "SELECT COUNT(*) FROM information_schema.tables WHERE table_name = 'periodos'";
            try (PreparedStatement stmt = conn.prepareStatement(checkPeriodos)) {
                ResultSet rs = stmt.executeQuery();
                if (rs.next() && rs.getInt(1) == 0) {
                    System.out.println("Tabla periodos no existe, creándola...");
                    
                    // Crear tabla periodos
                    String createPeriodos = """
                        CREATE TABLE periodos (
                            periodo_id INT PRIMARY KEY,
                            mes INT NOT NULL,
                            anio INT NOT NULL,
                            descripcion VARCHAR(50) NOT NULL
                        )
                    """;
                    
                    try (PreparedStatement createStmt = conn.prepareStatement(createPeriodos)) {
                        createStmt.executeUpdate();
                    }
                    
                    // Insertar períodos del año 2025
                    String insertPeriodos = """
                        INSERT INTO periodos (periodo_id, mes, anio, descripcion) VALUES
                        (1, 1, 2025, 'Enero 2025'),
                        (2, 2, 2025, 'Febrero 2025'),
                        (3, 3, 2025, 'Marzo 2025'),
                        (4, 4, 2025, 'Abril 2025'),
                        (5, 5, 2025, 'Mayo 2025'),
                        (6, 6, 2025, 'Junio 2025'),
                        (7, 7, 2025, 'Julio 2025'),
                        (8, 8, 2025, 'Agosto 2025'),
                        (9, 9, 2025, 'Septiembre 2025'),
                        (10, 10, 2025, 'Octubre 2025'),
                        (11, 11, 2025, 'Noviembre 2025'),
                        (12, 12, 2025, 'Diciembre 2025')
                    """;
                    
                    try (PreparedStatement insertStmt = conn.prepareStatement(insertPeriodos)) {
                        insertStmt.executeUpdate();
                    }
                    
                    System.out.println("Tabla periodos creada y poblada correctamente");
                } else {
                    // Verificar si la tabla existe pero no tiene la columna descripcion
                    String checkDescripcion = "SELECT COUNT(*) FROM information_schema.columns WHERE table_name = 'periodos' AND column_name = 'descripcion'";
                    try (PreparedStatement stmtDesc = conn.prepareStatement(checkDescripcion)) {
                        ResultSet rsDesc = stmtDesc.executeQuery();
                        if (rsDesc.next() && rsDesc.getInt(1) == 0) {
                            System.out.println("Tabla periodos existe pero no tiene columna descripcion, agregándola...");
                            
                            // Agregar columna descripcion
                            String alterTable = "ALTER TABLE periodos ADD COLUMN descripcion VARCHAR(50) NOT NULL DEFAULT ''";
                            try (PreparedStatement alterStmt = conn.prepareStatement(alterTable)) {
                                alterStmt.executeUpdate();
                            }
                            
                            // Actualizar las descripciones existentes
                            String updateDescripciones = """
                                UPDATE periodos SET descripcion = 
                                CASE periodo_id
                                    WHEN 1 THEN 'Enero 2025'
                                    WHEN 2 THEN 'Febrero 2025'
                                    WHEN 3 THEN 'Marzo 2025'
                                    WHEN 4 THEN 'Abril 2025'
                                    WHEN 5 THEN 'Mayo 2025'
                                    WHEN 6 THEN 'Junio 2025'
                                    WHEN 7 THEN 'Julio 2025'
                                    WHEN 8 THEN 'Agosto 2025'
                                    WHEN 9 THEN 'Septiembre 2025'
                                    WHEN 10 THEN 'Octubre 2025'
                                    WHEN 11 THEN 'Noviembre 2025'
                                    WHEN 12 THEN 'Diciembre 2025'
                                END
                                WHERE periodo_id BETWEEN 1 AND 12
                            """;
                            
                            try (PreparedStatement updateStmt = conn.prepareStatement(updateDescripciones)) {
                                updateStmt.executeUpdate();
                            }
                            
                            System.out.println("Columna descripcion agregada y actualizada correctamente");
                        }
                    }
                }
            }
            
            // Verificar si existe la tabla transacciones_pago
            String checkTransacciones = "SELECT COUNT(*) FROM information_schema.tables WHERE table_name = 'transacciones_pago'";
            try (PreparedStatement stmt = conn.prepareStatement(checkTransacciones)) {
                ResultSet rs = stmt.executeQuery();
                if (rs.next() && rs.getInt(1) == 0) {
                    System.out.println("Tabla transacciones_pago no existe, creándola...");
                    
                    // Crear tabla transacciones_pago
                    String createTransacciones = """
                        CREATE TABLE transacciones_pago (
                            transaccion_id INT AUTO_INCREMENT PRIMARY KEY,
                            usuario_id INT NOT NULL,
                            fecha_transaccion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            monto_total DECIMAL(10,2) NOT NULL,
                            monto_recibido DECIMAL(10,2) NOT NULL,
                            cambio DECIMAL(10,2) NOT NULL,
                            meses_pagados TEXT NOT NULL,
                            observaciones TEXT,
                            FOREIGN KEY (usuario_id) REFERENCES usuarios(usuario_id)
                        )
                    """;
                    
                    try (PreparedStatement createStmt = conn.prepareStatement(createTransacciones)) {
                        createStmt.executeUpdate();
                    }
                    
                    System.out.println("Tabla transacciones_pago creada correctamente");
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error verificando/creando tablas: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Busca un usuario por identificador
     */
    public Usuario buscarUsuario(String identificador) {
        String sql = "SELECT * FROM usuarios WHERE identificador = ? AND estado = 1";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, identificador);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Usuario(
                    rs.getInt("usuario_id"),
                    rs.getString("identificador"),
                    rs.getString("nombre"),
                    rs.getString("apellidoPaterno"),
                    rs.getString("apellidoMaterno"),
                    rs.getString("sector"),
                    rs.getBoolean("estado")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Busca usuarios por nombre (nombre, apellido paterno o apellido materno)
     */
    public List<Usuario> buscarUsuariosPorNombre(String nombre) {
        String sql = """
            SELECT * FROM usuarios 
            WHERE (nombre LIKE ? OR apellidoPaterno LIKE ? OR apellidoMaterno LIKE ?) 
            AND estado = 1 
            ORDER BY nombre, apellidoPaterno, apellidoMaterno
        """;
        
        List<Usuario> usuarios = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String busqueda = "%" + nombre + "%";
            stmt.setString(1, busqueda);
            stmt.setString(2, busqueda);
            stmt.setString(3, busqueda);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Usuario usuario = new Usuario(
                    rs.getInt("usuario_id"),
                    rs.getString("identificador"),
                    rs.getString("nombre"),
                    rs.getString("apellidoPaterno"),
                    rs.getString("apellidoMaterno"),
                    rs.getString("sector"),
                    rs.getBoolean("estado")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return usuarios;
    }
    
    /**
     * Obtiene el estado de pagos de un usuario
     */
    public List<Object[]> obtenerEstadoPagos(int usuarioId) {
        List<Object[]> pagos = new ArrayList<>();
        int mesActual = LocalDateTime.now().getMonthValue();
        
        String sql = """
            SELECT 
                per.periodo_id,
                per.mes,
                per.anio,
                per.descripcion,
                COALESCE(p.monto, 0) as monto_pagado,
                CASE 
                    WHEN p.pago_id IS NULL OR p.monto = 0 THEN 0 
                    ELSE 1 
                END as pagado
            FROM periodos per
            LEFT JOIN pagos p ON p.periodo_id = per.periodo_id AND p.usuario_id = ?
            WHERE per.periodo_id BETWEEN 1 AND 12
            ORDER BY per.periodo_id
        """;
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Object[] pago = {
                    rs.getInt("periodo_id"),
                    rs.getInt("mes"),
                    rs.getInt("anio"),
                    rs.getString("descripcion"),
                    rs.getDouble("monto_pagado"),
                    rs.getBoolean("pagado")
                };
                pagos.add(pago);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return pagos;
    }
    
    /**
     * Calcula el monto total de los meses seleccionados
     */
    public double calcularMontoTotal(List<Integer> mesesSeleccionados) {
        // Monto fijo por mes (puedes ajustar según tus necesidades)
        double montoPorMes = 60.0; // $60 por mes
        return mesesSeleccionados.size() * montoPorMes;
    }
    
    /**
     * Calcula el cambio
     */
    public double calcularCambio(double montoTotal, double montoRecibido) {
        return montoRecibido - montoTotal;
    }
    
    /**
     * Registra el pago de los meses seleccionados
     */
    public boolean registrarPago(int usuarioId, List<Integer> mesesSeleccionados, 
                               double montoTotal, double montoRecibido, double cambio, 
                               String observaciones) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getInstance().getConnection();
            conn.setAutoCommit(false);
            
            // 1. Registrar los pagos individuales
            String sqlPago = "INSERT INTO pagos (usuario_id, periodo_id, monto, fecha_pago) VALUES (?, ?, ?, NOW()) " +
                           "ON DUPLICATE KEY UPDATE monto = VALUES(monto), fecha_pago = NOW()";
            
            try (PreparedStatement stmt = conn.prepareStatement(sqlPago)) {
                for (Integer periodoId : mesesSeleccionados) {
                    stmt.setInt(1, usuarioId);
                    stmt.setInt(2, periodoId);
                    stmt.setDouble(3, 60.0); // $60 por mes
                    stmt.executeUpdate();
                }
            }
            
            // 2. Registrar la transacción
            String sqlTransaccion = """
                INSERT INTO transacciones_pago 
                (usuario_id, monto_total, monto_recibido, cambio, meses_pagados, observaciones) 
                VALUES (?, ?, ?, ?, ?, ?)
            """;
            
            String mesesPagados = mesesSeleccionados.stream()
                .map(String::valueOf)
                .reduce((a, b) -> a + "," + b)
                .orElse("");
            
            try (PreparedStatement stmt = conn.prepareStatement(sqlTransaccion)) {
                stmt.setInt(1, usuarioId);
                stmt.setDouble(2, montoTotal);
                stmt.setDouble(3, montoRecibido);
                stmt.setDouble(4, cambio);
                stmt.setString(5, mesesPagados);
                stmt.setString(6, observaciones);
                stmt.executeUpdate();
            }
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Obtiene el historial de transacciones de un usuario
     */
    public List<TransaccionPago> obtenerHistorialTransacciones(int usuarioId) {
        List<TransaccionPago> transacciones = new ArrayList<>();
        
        String sql = """
            SELECT 
                t.transaccion_id,
                t.usuario_id,
                CONCAT(u.nombre, ' ', u.apellidoPaterno, ' ', u.apellidoMaterno) as nombre_usuario,
                u.identificador,
                t.fecha_transaccion,
                t.monto_total,
                t.monto_recibido,
                t.cambio,
                t.meses_pagados,
                t.observaciones
            FROM transacciones_pago t
            JOIN usuarios u ON t.usuario_id = u.usuario_id
            WHERE t.usuario_id = ?
            ORDER BY t.fecha_transaccion DESC
        """;
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                TransaccionPago transaccion = new TransaccionPago(
                    rs.getInt("transaccion_id"),
                    rs.getInt("usuario_id"),
                    rs.getString("nombre_usuario"),
                    rs.getString("identificador"),
                    rs.getTimestamp("fecha_transaccion").toLocalDateTime(),
                    rs.getDouble("monto_total"),
                    rs.getDouble("monto_recibido"),
                    rs.getDouble("cambio"),
                    rs.getString("meses_pagados"),
                    rs.getString("observaciones")
                );
                transacciones.add(transaccion);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return transacciones;
    }
} 