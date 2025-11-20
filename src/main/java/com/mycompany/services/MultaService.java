package com.mycompany.services;

import com.mycompany.models.Multa;
import com.mycompany.database.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MultaService {
    
    /**
     * Detecta automáticamente usuarios que deben multas (3+ meses sin pagar)
     * @return Lista de usuarios con multas
     */
    public List<Multa> detectarMultas() {
        List<Multa> multas = new ArrayList<>();
        
        System.out.println("=== DETECTANDO MULTAS ===");
        
        // Obtener el mes actual (1-12)
        int mesActual = LocalDate.now().getMonthValue();
        System.out.println("Mes actual: " + mesActual);
        
        String sql = """
            SELECT 
                u.usuario_id,
                u.identificador,
                u.nombre,
                u.apellidoPaterno,
                u.apellidoMaterno,
                u.sector,
                COUNT(
                    CASE 
                        WHEN p.pago_id IS NULL OR p.monto = 0 THEN 1 
                    END
                ) AS meses_sin_pagar,
                GROUP_CONCAT(
                    CASE 
                        WHEN p.pago_id IS NULL OR p.monto = 0 
                        THEN CONCAT('Mes ', per.mes, '/', per.anio)
                    END
                    ORDER BY per.anio, per.mes
                    SEPARATOR ', '
                ) AS meses_atrasados
            FROM usuarios u
            CROSS JOIN periodos per
            LEFT JOIN pagos p 
                ON u.usuario_id = p.usuario_id 
                AND p.periodo_id = per.periodo_id
            WHERE u.estado = 1
              AND per.periodo_id BETWEEN 1 AND ?
            GROUP BY 
                u.usuario_id, 
                u.identificador, 
                u.nombre, 
                u.apellidoPaterno, 
                u.apellidoMaterno, 
                u.sector
            HAVING meses_sin_pagar >= 3
            ORDER BY meses_sin_pagar DESC, u.nombre
        """;
        
        System.out.println("SQL Query: " + sql);
        System.out.println("Mes actual para la consulta: " + mesActual);
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, mesActual);
            System.out.println("Ejecutando consulta con mes actual: " + mesActual);
            
            try (ResultSet rs = stmt.executeQuery()) {
                System.out.println("Ejecutando consulta...");
                int contador = 0;
                
                while (rs.next()) {
                    contador++;
                    int mesesSinPagar = rs.getInt("meses_sin_pagar");
                    String mesesAtrasados = rs.getString("meses_atrasados");
                    
                    System.out.println("Usuario encontrado #" + contador + ": " + 
                                     rs.getString("nombre") + " " + rs.getString("apellidoPaterno") + 
                                     " - Meses sin pagar: " + mesesSinPagar);
                    
                    // Solo incluir si tiene 3 o más meses sin pagar
                    if (mesesSinPagar >= 3) {
                        Multa multa = new Multa(
                            rs.getInt("usuario_id"),
                            rs.getString("identificador"),
                            rs.getString("nombre"),
                            rs.getString("apellidoPaterno"),
                            rs.getString("apellidoMaterno"),
                            rs.getString("sector"),
                            mesesSinPagar,
                            mesesAtrasados != null ? mesesAtrasados : ""
                        );
                        multas.add(multa);
                        System.out.println("Multa agregada para: " + multa.getNombre() + " " + multa.getApellidoPaterno());
                    }
                }
                
                System.out.println("Total de usuarios procesados: " + contador);
                System.out.println("Total de multas generadas: " + multas.size());
            }
            
        } catch (SQLException e) {
            System.err.println("Error en detectarMultas: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("=== FIN DETECCIÓN DE MULTAS ===");
        return multas;
    }
    
    /**
     * Obtiene el total de multas acumuladas
     * @return Total de multas en pesos
     */
    public int obtenerTotalMultas() {
        List<Multa> multas = detectarMultas();
        return multas.stream()
                    .mapToInt(Multa::getMontoMulta)
                    .sum();
    }
    
    /**
     * Obtiene el número de usuarios con multas
     * @return Cantidad de usuarios con multas
     */
    public int obtenerCantidadUsuariosConMultas() {
        return detectarMultas().size();
    }
    
    /**
     * Obtiene estadísticas de multas
     * @return Array con [totalMultas, cantidadUsuarios, promedioMulta]
     */
    public double[] obtenerEstadisticasMultas() {
        List<Multa> multas = detectarMultas();
        int totalMultas = multas.stream().mapToInt(Multa::getMontoMulta).sum();
        int cantidadUsuarios = multas.size();
        double promedioMulta = cantidadUsuarios > 0 ? (double) totalMultas / cantidadUsuarios : 0;
        
        return new double[]{totalMultas, cantidadUsuarios, promedioMulta};
    }
    
    /**
     * Verifica si un usuario específico tiene multas
     * @param usuarioId ID del usuario
     * @return true si tiene multas, false en caso contrario
     */
    public boolean usuarioTieneMultas(int usuarioId) {
        int mesActual = LocalDate.now().getMonthValue();
        
        String sql = """
            SELECT COUNT(*) as meses_sin_pagar
            FROM periodos per
            LEFT JOIN pagos p 
                ON p.usuario_id = ? 
                AND p.periodo_id = per.periodo_id
            WHERE per.periodo_id BETWEEN 1 AND ?
              AND (p.pago_id IS NULL OR p.monto = 0)
        """;
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, usuarioId);
            stmt.setInt(2, mesActual);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("meses_sin_pagar") >= 3;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
} 