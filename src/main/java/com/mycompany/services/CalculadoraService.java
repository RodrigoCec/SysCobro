package com.mycompany.services;

import com.mycompany.models.EstadoPagos;
import java.util.List;
import java.util.ArrayList;

public class CalculadoraService {
    
    private static final double MONTO_POR_MES = 60.0;
    
    /**
     * Calcula el total de meses seleccionados
     */
    public int calcularMesesSeleccionados(EstadoPagos estadoPagos) {
        int mesesSeleccionados = 0;
        
        if (estadoPagos.isEnero()) mesesSeleccionados++;
        if (estadoPagos.isFebrero()) mesesSeleccionados++;
        if (estadoPagos.isMarzo()) mesesSeleccionados++;
        if (estadoPagos.isAbril()) mesesSeleccionados++;
        if (estadoPagos.isMayo()) mesesSeleccionados++;
        if (estadoPagos.isJunio()) mesesSeleccionados++;
        if (estadoPagos.isJulio()) mesesSeleccionados++;
        if (estadoPagos.isAgosto()) mesesSeleccionados++;
        if (estadoPagos.isSeptiembre()) mesesSeleccionados++;
        if (estadoPagos.isOctubre()) mesesSeleccionados++;
        if (estadoPagos.isNoviembre()) mesesSeleccionados++;
        if (estadoPagos.isDiciembre()) mesesSeleccionados++;
        
        return mesesSeleccionados;
    }
    
    /**
     * Calcula el monto total basado en los meses seleccionados
     */
    public double calcularMontoTotal(EstadoPagos estadoPagos) {
        int mesesSeleccionados = calcularMesesSeleccionados(estadoPagos);
        return mesesSeleccionados * MONTO_POR_MES;
    }
    
    /**
     * Calcula el cambio basado en el monto recibido y el total
     */
    public double calcularCambio(double montoRecibido, double montoTotal) {
        return montoRecibido - montoTotal;
    }
    
    /**
     * Obtiene la lista de meses seleccionados como texto
     */
    public String obtenerMesesSeleccionados(EstadoPagos estadoPagos) {
        List<String> meses = new ArrayList<>();
        
        if (estadoPagos.isEnero()) meses.add("Enero");
        if (estadoPagos.isFebrero()) meses.add("Febrero");
        if (estadoPagos.isMarzo()) meses.add("Marzo");
        if (estadoPagos.isAbril()) meses.add("Abril");
        if (estadoPagos.isMayo()) meses.add("Mayo");
        if (estadoPagos.isJunio()) meses.add("Junio");
        if (estadoPagos.isJulio()) meses.add("Julio");
        if (estadoPagos.isAgosto()) meses.add("Agosto");
        if (estadoPagos.isSeptiembre()) meses.add("Septiembre");
        if (estadoPagos.isOctubre()) meses.add("Octubre");
        if (estadoPagos.isNoviembre()) meses.add("Noviembre");
        if (estadoPagos.isDiciembre()) meses.add("Diciembre");
        
        return String.join(", ", meses);
    }
    
    /**
     * Valida que el monto recibido sea suficiente
     */
    public boolean validarMontoRecibido(double montoRecibido, double montoTotal) {
        return montoRecibido >= montoTotal;
    }
    
    /**
     * Formatea el monto como moneda
     */
    public String formatearMoneda(double monto) {
        return String.format("$%.2f", monto);
    }
    
    /**
     * Obtiene el monto por mes
     */
    public double getMontoPorMes() {
        return MONTO_POR_MES;
    }
} 