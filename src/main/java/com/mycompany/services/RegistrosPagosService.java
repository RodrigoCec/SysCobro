package com.mycompany.services;

import com.mycompany.database.DatabaseConnection;
import com.mycompany.models.RegistroPago;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistrosPagosService {
    
    public List<RegistroPago> obtenerRegistrosPagos(String usuario, LocalDate fechaDesde, 
                                                   LocalDate fechaHasta) {
        List<RegistroPago> registros = new ArrayList<>();
        
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT tp.transaccion_id, tp.fecha_transaccion, tp.monto_total, tp.monto_recibido, tp.cambio, ");
        sql.append("tp.observaciones, tp.meses_pagados, ");
        sql.append("u.identificador, u.nombre, u.apellidoPaterno, u.apellidoMaterno, u.sector ");
        sql.append("FROM transacciones_pago tp ");
        sql.append("INNER JOIN usuarios u ON tp.usuario_id = u.usuario_id ");
        sql.append("WHERE 1=1 ");
        
        List<Object> params = new ArrayList<>();
        int paramIndex = 1;
        
        // Filtro por nombre o identificador de usuario (opcional)
        if (usuario != null && !usuario.trim().isEmpty()) {
            sql.append("AND (u.identificador = ? OR u.nombre LIKE ? OR u.apellidoPaterno LIKE ? OR u.apellidoMaterno LIKE ?) ");
            String exactIdentificador = usuario.trim();
            String likeParam = "%" + usuario.trim() + "%";
            params.add(exactIdentificador);  // Búsqueda exacta por identificador
            params.add(likeParam);           // Búsqueda por nombre
            params.add(likeParam);           // Búsqueda por apellido paterno
            params.add(likeParam);           // Búsqueda por apellido materno
        }
        
        // Filtro por fecha desde (opcional)
        if (fechaDesde != null) {
            sql.append("AND DATE(tp.fecha_transaccion) >= ? ");
            params.add(fechaDesde);
        }
        
        // Filtro por fecha hasta (opcional)
        if (fechaHasta != null) {
            sql.append("AND DATE(tp.fecha_transaccion) <= ? ");
            params.add(fechaHasta);
        }
        

        
        sql.append("ORDER BY tp.fecha_transaccion DESC");
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            
            // Establecer parámetros
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    RegistroPago registro = new RegistroPago();
                    registro.setId(rs.getInt("transaccion_id"));
                    registro.setFechaHora(rs.getTimestamp("fecha_transaccion").toLocalDateTime());
                    registro.setIdentificador(rs.getString("identificador"));
                    registro.setNombre(rs.getString("nombre"));
                    registro.setApellidoPaterno(rs.getString("apellidoPaterno"));
                    registro.setApellidoMaterno(rs.getString("apellidoMaterno"));
                    registro.setSector(rs.getString("sector"));
                    registro.setMesesPagados(rs.getString("meses_pagados"));
                    registro.setMontoPagado(rs.getDouble("monto_total"));
                    registro.setMontoRecibido(rs.getDouble("monto_recibido"));
                    registro.setCambio(rs.getDouble("cambio"));
                    registro.setObservaciones(rs.getString("observaciones"));
                    
                    registros.add(registro);
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Error al obtener registros de pagos: " + e.getMessage());
        }
        
        return registros;
    }
    
    public List<RegistroPago> obtenerTodosLosRegistros() {
        return obtenerRegistrosPagos(null, null, null);
    }
    
    /**
     * Calcula el monto total sumando todos los montos pagados (no recibido ni cambio)
     */
    public double calcularTotalMonto(List<RegistroPago> registros) {
        return registros.stream()
                .mapToDouble(RegistroPago::getMontoPagado)
                .sum();
    }
    
    public double calcularPromedioMonto(List<RegistroPago> registros) {
        if (registros.isEmpty()) {
            return 0.0;
        }
        return calcularTotalMonto(registros) / registros.size();
    }
    
    public long contarUsuariosUnicos(List<RegistroPago> registros) {
        return registros.stream()
                .map(RegistroPago::getIdentificador)
                .distinct()
                .count();
    }
    
    public List<String> obtenerSectoresDisponibles() {
        List<String> sectores = new ArrayList<>();
        
        String sql = "SELECT DISTINCT sector FROM usuarios WHERE estado = 1 ORDER BY sector";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                sectores.add(rs.getString("sector"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Error al obtener sectores: " + e.getMessage());
        }
        
        return sectores;
    }
    
    public List<RegistroPago> obtenerRegistrosPorFecha(LocalDate fecha) {
        return obtenerRegistrosPagos(null, fecha, fecha);
    }
    
    public List<RegistroPago> obtenerRegistrosPorUsuario(String identificador) {
        return obtenerRegistrosPagos(identificador, null, null);
    }
} 