package com.mycompany.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import java.time.LocalDateTime;

public class PagoMensual {
    private final IntegerProperty monto;
    private final StringProperty estado;
    private LocalDateTime fechaPago;
    private final int periodoId;
    
    public PagoMensual(Integer monto, int periodoId) {
        this.monto = new SimpleIntegerProperty(monto != null ? monto : 0);
        this.estado = new SimpleStringProperty(monto != null ? String.valueOf(monto) : "");
        this.periodoId = periodoId;
    }
    
    public Integer getMonto() {
        return monto.get();
    }
    
    public void setMonto(Integer value) {
        monto.set(value);
        estado.set(value != null && value > 0 ? String.valueOf(value) : "");
    }
    
    public IntegerProperty montoProperty() {
        return monto;
    }
    
    public String getEstado() {
        return estado.get();
    }
    
    public void setEstado(String value) {
        estado.set(value);
        try {
            if (value != null && !value.trim().isEmpty()) {
                monto.set(Integer.parseInt(value.trim()));
            } else {
                monto.set(0);
            }
        } catch (NumberFormatException e) {
            monto.set(0);
            estado.set("");
        }
    }
    
    public StringProperty estadoProperty() {
        return estado;
    }
    
    public LocalDateTime getFechaPago() {
        return fechaPago;
    }
    
    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }
    
    public int getPeriodoId() {
        return periodoId;
    }
} 