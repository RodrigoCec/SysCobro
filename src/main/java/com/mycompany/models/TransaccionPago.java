package com.mycompany.models;

import javafx.beans.property.*;
import java.time.LocalDateTime;

public class TransaccionPago {
    private final IntegerProperty transaccionId;
    private final IntegerProperty usuarioId;
    private final StringProperty nombreUsuario;
    private final StringProperty identificadorUsuario;
    private final ObjectProperty<LocalDateTime> fechaTransaccion;
    private final DoubleProperty montoTotal;
    private final DoubleProperty montoRecibido;
    private final DoubleProperty cambio;
    private final StringProperty mesesPagados;
    private final StringProperty observaciones;

    public TransaccionPago(int transaccionId, int usuarioId, String nombreUsuario, String identificadorUsuario,
                          LocalDateTime fechaTransaccion, double montoTotal, double montoRecibido, 
                          double cambio, String mesesPagados, String observaciones) {
        this.transaccionId = new SimpleIntegerProperty(transaccionId);
        this.usuarioId = new SimpleIntegerProperty(usuarioId);
        this.nombreUsuario = new SimpleStringProperty(nombreUsuario);
        this.identificadorUsuario = new SimpleStringProperty(identificadorUsuario);
        this.fechaTransaccion = new SimpleObjectProperty<>(fechaTransaccion);
        this.montoTotal = new SimpleDoubleProperty(montoTotal);
        this.montoRecibido = new SimpleDoubleProperty(montoRecibido);
        this.cambio = new SimpleDoubleProperty(cambio);
        this.mesesPagados = new SimpleStringProperty(mesesPagados);
        this.observaciones = new SimpleStringProperty(observaciones);
    }

    // Getters y Setters
    public int getTransaccionId() { return transaccionId.get(); }
    public IntegerProperty transaccionIdProperty() { return transaccionId; }
    public void setTransaccionId(int transaccionId) { this.transaccionId.set(transaccionId); }

    public int getUsuarioId() { return usuarioId.get(); }
    public IntegerProperty usuarioIdProperty() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId.set(usuarioId); }

    public String getNombreUsuario() { return nombreUsuario.get(); }
    public StringProperty nombreUsuarioProperty() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario.set(nombreUsuario); }

    public String getIdentificadorUsuario() { return identificadorUsuario.get(); }
    public StringProperty identificadorUsuarioProperty() { return identificadorUsuario; }
    public void setIdentificadorUsuario(String identificadorUsuario) { this.identificadorUsuario.set(identificadorUsuario); }

    public LocalDateTime getFechaTransaccion() { return fechaTransaccion.get(); }
    public ObjectProperty<LocalDateTime> fechaTransaccionProperty() { return fechaTransaccion; }
    public void setFechaTransaccion(LocalDateTime fechaTransaccion) { this.fechaTransaccion.set(fechaTransaccion); }

    public double getMontoTotal() { return montoTotal.get(); }
    public DoubleProperty montoTotalProperty() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { this.montoTotal.set(montoTotal); }

    public double getMontoRecibido() { return montoRecibido.get(); }
    public DoubleProperty montoRecibidoProperty() { return montoRecibido; }
    public void setMontoRecibido(double montoRecibido) { this.montoRecibido.set(montoRecibido); }

    public double getCambio() { return cambio.get(); }
    public DoubleProperty cambioProperty() { return cambio; }
    public void setCambio(double cambio) { this.cambio.set(cambio); }

    public String getMesesPagados() { return mesesPagados.get(); }
    public StringProperty mesesPagadosProperty() { return mesesPagados; }
    public void setMesesPagados(String mesesPagados) { this.mesesPagados.set(mesesPagados); }

    public String getObservaciones() { return observaciones.get(); }
    public StringProperty observacionesProperty() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones.set(observaciones); }

    @Override
    public String toString() {
        return String.format("Transacción #%d - %s - $%.2f", 
                           getTransaccionId(), getNombreUsuario(), getMontoTotal());
    }
} 