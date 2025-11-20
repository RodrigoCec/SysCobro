package com.mycompany.models;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;

public class Multa {
    private final IntegerProperty usuarioId;
    private final StringProperty identificador;
    private final StringProperty nombre;
    private final StringProperty apellidoPaterno;
    private final StringProperty apellidoMaterno;
    private final StringProperty sector;
    private final IntegerProperty mesesSinPagar;
    private final IntegerProperty montoMulta;
    private final StringProperty mesesAtrasados;
    
    public Multa(int usuarioId, String identificador, String nombre, String apellidoPaterno, 
                 String apellidoMaterno, String sector, int mesesSinPagar, String mesesAtrasados) {
        this.usuarioId = new SimpleIntegerProperty(usuarioId);
        this.identificador = new SimpleStringProperty(identificador);
        this.nombre = new SimpleStringProperty(nombre);
        this.apellidoPaterno = new SimpleStringProperty(apellidoPaterno);
        this.apellidoMaterno = new SimpleStringProperty(apellidoMaterno);
        this.sector = new SimpleStringProperty(sector);
        this.mesesSinPagar = new SimpleIntegerProperty(mesesSinPagar);
        this.montoMulta = new SimpleIntegerProperty(calcularMulta(mesesSinPagar));
        this.mesesAtrasados = new SimpleStringProperty(mesesAtrasados);
    }
    
    private int calcularMulta(int mesesSinPagar) {
        // Multa de $700 por cada período de 3 meses sin pagar
        if (mesesSinPagar <= 3) {
            return 0; // No hay multa si no han pasado 3 meses
        }
        // Calcular cuántos períodos completos de 3 meses han pasado
        int periodosCompletos = (mesesSinPagar - 1) / 3; // -1 para no contar el primer período
        return periodosCompletos * 700; // $700 por cada período de 3 meses
    }
    
    // Getters para propiedades
    public int getUsuarioId() { return usuarioId.get(); }
    public String getIdentificador() { return identificador.get(); }
    public String getNombre() { return nombre.get(); }
    public String getApellidoPaterno() { return apellidoPaterno.get(); }
    public String getApellidoMaterno() { return apellidoMaterno.get(); }
    public String getSector() { return sector.get(); }
    public int getMesesSinPagar() { return mesesSinPagar.get(); }
    public int getMontoMulta() { return montoMulta.get(); }
    public String getMesesAtrasados() { return mesesAtrasados.get(); }
    
    // Setters
    public void setUsuarioId(int usuarioId) { this.usuarioId.set(usuarioId); }
    public void setIdentificador(String identificador) { this.identificador.set(identificador); }
    public void setNombre(String nombre) { this.nombre.set(nombre); }
    public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno.set(apellidoPaterno); }
    public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno.set(apellidoMaterno); }
    public void setSector(String sector) { this.sector.set(sector); }
    public void setMesesSinPagar(int mesesSinPagar) { 
        this.mesesSinPagar.set(mesesSinPagar); 
        this.montoMulta.set(calcularMulta(mesesSinPagar));
    }
    public void setMesesAtrasados(String mesesAtrasados) { this.mesesAtrasados.set(mesesAtrasados); }
    
    // Properties para JavaFX
    public IntegerProperty usuarioIdProperty() { return usuarioId; }
    public StringProperty identificadorProperty() { return identificador; }
    public StringProperty nombreProperty() { return nombre; }
    public StringProperty apellidoPaternoProperty() { return apellidoPaterno; }
    public StringProperty apellidoMaternoProperty() { return apellidoMaterno; }
    public StringProperty sectorProperty() { return sector; }
    public IntegerProperty mesesSinPagarProperty() { return mesesSinPagar; }
    public IntegerProperty montoMultaProperty() { return montoMulta; }
    public StringProperty mesesAtrasadosProperty() { return mesesAtrasados; }
    
    @Override
    public String toString() {
        return String.format("Multa{usuario=%s %s, mesesSinPagar=%d, multa=$%d}", 
                           nombre.get(), apellidoPaterno.get(), mesesSinPagar.get(), montoMulta.get());
    }
} 