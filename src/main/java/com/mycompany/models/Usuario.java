package com.mycompany.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import java.util.HashMap;
import java.util.Map;

public class Usuario {
    private final IntegerProperty usuarioId;
    private final StringProperty identificador;
    private final StringProperty nombre;
    private final StringProperty apellidoPaterno;
    private final StringProperty apellidoMaterno;
    private final StringProperty sector;
    private final StringProperty total;
    private boolean estado;
    private final Map<Integer, PagoMensual> pagosPorPeriodo;

    public Usuario(int usuarioId, String identificador, String nombre, String apellidoPaterno, 
                  String apellidoMaterno, String sector, boolean estado) {
        this.usuarioId = new SimpleIntegerProperty(usuarioId);
        this.identificador = new SimpleStringProperty(identificador);
        this.nombre = new SimpleStringProperty(nombre);
        this.apellidoPaterno = new SimpleStringProperty(apellidoPaterno);
        this.apellidoMaterno = new SimpleStringProperty(apellidoMaterno);
        this.sector = new SimpleStringProperty(sector);
        this.total = new SimpleStringProperty("0");
        this.estado = estado;
        this.pagosPorPeriodo = new HashMap<>();
    }

    // Getters y setters para usuarioId
    public int getUsuarioId() {
        return usuarioId.get();
    }
    
    public IntegerProperty usuarioIdProperty() {
        return usuarioId;
    }

    // Getters y setters para identificador
    public String getIdentificador() {
        return identificador.get();
    }
    public void setIdentificador(String value) {
        identificador.set(value);
    }
    public StringProperty identificadorProperty() {
        return identificador;
    }

    // Getters y setters para nombre
    public String getNombre() {
        return nombre.get();
    }
    public void setNombre(String value) {
        nombre.set(value);
    }
    public StringProperty nombreProperty() {
        return nombre;
    }

    // Getters y setters para apellidoPaterno
    public String getApellidoPaterno() {
        return apellidoPaterno.get();
    }
    public void setApellidoPaterno(String value) {
        apellidoPaterno.set(value);
    }
    public StringProperty apellidoPaternoProperty() {
        return apellidoPaterno;
    }

    // Getters y setters para apellidoMaterno
    public String getApellidoMaterno() {
        return apellidoMaterno.get();
    }
    public void setApellidoMaterno(String value) {
        apellidoMaterno.set(value);
    }
    public StringProperty apellidoMaternoProperty() {
        return apellidoMaterno;
    }

    // Getters y setters para sector
    public String getSector() {
        return sector.get();
    }
    public void setSector(String value) {
        sector.set(value);
    }
    public StringProperty sectorProperty() {
        return sector;
    }

    public String getTotal() {
        return total.get();
    }

    public void setTotal(String value) {
        total.set(value);
    }

    public StringProperty totalProperty() {
        return total;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getEstadoTexto() {
        return estado ? "Activo" : "Inactivo";
    }

    public void actualizarTotal() {
        int suma = pagosPorPeriodo.values().stream()
            .mapToInt(PagoMensual::getMonto)
            .sum();
        setTotal(String.format("%,d", suma)); // Formato con separadores de miles
    }

    // Métodos para manejar pagos
    public void setPago(int periodoId, Integer monto) {
        pagosPorPeriodo.computeIfAbsent(periodoId, k -> new PagoMensual(monto, periodoId));
        pagosPorPeriodo.get(periodoId).setMonto(monto);
        actualizarTotal();
    }

    public PagoMensual getPago(int periodoId) {
        return pagosPorPeriodo.computeIfAbsent(periodoId, k -> new PagoMensual(null, periodoId));
    }

    public Map<Integer, PagoMensual> getPagosPorPeriodo() {
        return pagosPorPeriodo;
    }
} 