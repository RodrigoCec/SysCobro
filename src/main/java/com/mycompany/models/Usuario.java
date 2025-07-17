package com.mycompany.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Usuario {
    private final StringProperty nombre;
    private final StringProperty apellidoPaterno;
    private final StringProperty apellidoMaterno;
    private final StringProperty domicilio;
    private final StringProperty sector;

    public Usuario(String nombre, String apellidoPaterno, String apellidoMaterno, String domicilio, String sector) {
        this.nombre = new SimpleStringProperty(nombre);
        this.apellidoPaterno = new SimpleStringProperty(apellidoPaterno);
        this.apellidoMaterno = new SimpleStringProperty(apellidoMaterno);
        this.domicilio = new SimpleStringProperty(domicilio);
        this.sector = new SimpleStringProperty(sector);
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

    // Getters y setters para domicilio
    public String getDomicilio() {
        return domicilio.get();
    }
    public void setDomicilio(String value) {
        domicilio.set(value);
    }
    public StringProperty domicilioProperty() {
        return domicilio;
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
} 