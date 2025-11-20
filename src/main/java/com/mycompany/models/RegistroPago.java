package com.mycompany.models;

import javafx.beans.property.*;
import java.time.LocalDateTime;

public class RegistroPago {
    private final IntegerProperty id;
    private final ObjectProperty<LocalDateTime> fechaHora;
    private final StringProperty identificador;
    private final StringProperty nombre;
    private final StringProperty apellidoPaterno;
    private final StringProperty apellidoMaterno;
    private final StringProperty sector;
    private final StringProperty mesesPagados;
    private final DoubleProperty montoPagado;
    private final DoubleProperty montoRecibido;
    private final DoubleProperty cambio;
    private final StringProperty observaciones;
    
    public RegistroPago() {
        this.id = new SimpleIntegerProperty();
        this.fechaHora = new SimpleObjectProperty<>();
        this.identificador = new SimpleStringProperty("");
        this.nombre = new SimpleStringProperty("");
        this.apellidoPaterno = new SimpleStringProperty("");
        this.apellidoMaterno = new SimpleStringProperty("");
        this.sector = new SimpleStringProperty("");
        this.mesesPagados = new SimpleStringProperty("");
        this.montoPagado = new SimpleDoubleProperty(0.0);
        this.montoRecibido = new SimpleDoubleProperty(0.0);
        this.cambio = new SimpleDoubleProperty(0.0);
        this.observaciones = new SimpleStringProperty("");
    }
    
    public RegistroPago(int id, LocalDateTime fechaHora, String identificador, String nombre, 
                       String apellidoPaterno, String apellidoMaterno, String sector, 
                       String mesesPagados, double montoPagado, double montoRecibido, 
                       double cambio, String observaciones) {
        this.id = new SimpleIntegerProperty(id);
        this.fechaHora = new SimpleObjectProperty<>(fechaHora);
        this.identificador = new SimpleStringProperty(identificador);
        this.nombre = new SimpleStringProperty(nombre);
        this.apellidoPaterno = new SimpleStringProperty(apellidoPaterno);
        this.apellidoMaterno = new SimpleStringProperty(apellidoMaterno);
        this.sector = new SimpleStringProperty(sector);
        this.mesesPagados = new SimpleStringProperty(mesesPagados);
        this.montoPagado = new SimpleDoubleProperty(montoPagado);
        this.montoRecibido = new SimpleDoubleProperty(montoRecibido);
        this.cambio = new SimpleDoubleProperty(cambio);
        this.observaciones = new SimpleStringProperty(observaciones);
    }
    
    // Getters y Setters para id
    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }
    
    // Getters y Setters para fechaHora
    public LocalDateTime getFechaHora() { return fechaHora.get(); }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora.set(fechaHora); }
    public ObjectProperty<LocalDateTime> fechaHoraProperty() { return fechaHora; }
    
    // Getters y Setters para identificador
    public String getIdentificador() { return identificador.get(); }
    public void setIdentificador(String identificador) { this.identificador.set(identificador); }
    public StringProperty identificadorProperty() { return identificador; }
    
    // Getters y Setters para nombre
    public String getNombre() { return nombre.get(); }
    public void setNombre(String nombre) { this.nombre.set(nombre); }
    public StringProperty nombreProperty() { return nombre; }
    
    // Getters y Setters para apellidoPaterno
    public String getApellidoPaterno() { return apellidoPaterno.get(); }
    public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno.set(apellidoPaterno); }
    public StringProperty apellidoPaternoProperty() { return apellidoPaterno; }
    
    // Getters y Setters para apellidoMaterno
    public String getApellidoMaterno() { return apellidoMaterno.get(); }
    public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno.set(apellidoMaterno); }
    public StringProperty apellidoMaternoProperty() { return apellidoMaterno; }
    
    // Getters y Setters para sector
    public String getSector() { return sector.get(); }
    public void setSector(String sector) { this.sector.set(sector); }
    public StringProperty sectorProperty() { return sector; }
    
    // Getters y Setters para mesesPagados
    public String getMesesPagados() { return mesesPagados.get(); }
    public void setMesesPagados(String mesesPagados) { this.mesesPagados.set(mesesPagados); }
    public StringProperty mesesPagadosProperty() { return mesesPagados; }
    
    // Getters y Setters para montoPagado
    public double getMontoPagado() { return montoPagado.get(); }
    public void setMontoPagado(double montoPagado) { this.montoPagado.set(montoPagado); }
    public DoubleProperty montoPagadoProperty() { return montoPagado; }
    
    // Getters y Setters para montoRecibido
    public double getMontoRecibido() { return montoRecibido.get(); }
    public void setMontoRecibido(double montoRecibido) { this.montoRecibido.set(montoRecibido); }
    public DoubleProperty montoRecibidoProperty() { return montoRecibido; }
    
    // Getters y Setters para cambio
    public double getCambio() { return cambio.get(); }
    public void setCambio(double cambio) { this.cambio.set(cambio); }
    public DoubleProperty cambioProperty() { return cambio; }
    
    // Getters y Setters para observaciones
    public String getObservaciones() { return observaciones.get(); }
    public void setObservaciones(String observaciones) { this.observaciones.set(observaciones); }
    public StringProperty observacionesProperty() { return observaciones; }
    
    // Método para obtener el nombre completo
    public String getNombreCompleto() {
        return getNombre() + " " + getApellidoPaterno() + " " + getApellidoMaterno();
    }
    
    // Método para obtener solo la fecha
    public String getFecha() {
        if (getFechaHora() != null) {
            return getFechaHora().toLocalDate().toString();
        }
        return "";
    }
    
    // Método para obtener solo la hora
    public String getHora() {
        if (getFechaHora() != null) {
            return getFechaHora().toLocalTime().toString().substring(0, 5);
        }
        return "";
    }
} 