package com.mycompany.models;

import javafx.beans.property.*;

public class EstadoPagos {
    // Propiedades para el estado de cada mes (pagado o no)
    private final BooleanProperty enero;
    private final BooleanProperty febrero;
    private final BooleanProperty marzo;
    private final BooleanProperty abril;
    private final BooleanProperty mayo;
    private final BooleanProperty junio;
    private final BooleanProperty julio;
    private final BooleanProperty agosto;
    private final BooleanProperty septiembre;
    private final BooleanProperty octubre;
    private final BooleanProperty noviembre;
    private final BooleanProperty diciembre;
    
    // Propiedades para habilitar/deshabilitar cada mes
    private final BooleanProperty eneroHabilitado;
    private final BooleanProperty febreroHabilitado;
    private final BooleanProperty marzoHabilitado;
    private final BooleanProperty abrilHabilitado;
    private final BooleanProperty mayoHabilitado;
    private final BooleanProperty junioHabilitado;
    private final BooleanProperty julioHabilitado;
    private final BooleanProperty agostoHabilitado;
    private final BooleanProperty septiembreHabilitado;
    private final BooleanProperty octubreHabilitado;
    private final BooleanProperty noviembreHabilitado;
    private final BooleanProperty diciembreHabilitado;
    
    public EstadoPagos() {
        // Inicializar propiedades de estado de meses
        this.enero = new SimpleBooleanProperty(false);
        this.febrero = new SimpleBooleanProperty(false);
        this.marzo = new SimpleBooleanProperty(false);
        this.abril = new SimpleBooleanProperty(false);
        this.mayo = new SimpleBooleanProperty(false);
        this.junio = new SimpleBooleanProperty(false);
        this.julio = new SimpleBooleanProperty(false);
        this.agosto = new SimpleBooleanProperty(false);
        this.septiembre = new SimpleBooleanProperty(false);
        this.octubre = new SimpleBooleanProperty(false);
        this.noviembre = new SimpleBooleanProperty(false);
        this.diciembre = new SimpleBooleanProperty(false);
        
        // Inicializar propiedades de habilitación
        this.eneroHabilitado = new SimpleBooleanProperty(true);
        this.febreroHabilitado = new SimpleBooleanProperty(true);
        this.marzoHabilitado = new SimpleBooleanProperty(true);
        this.abrilHabilitado = new SimpleBooleanProperty(true);
        this.mayoHabilitado = new SimpleBooleanProperty(true);
        this.junioHabilitado = new SimpleBooleanProperty(true);
        this.julioHabilitado = new SimpleBooleanProperty(true);
        this.agostoHabilitado = new SimpleBooleanProperty(true);
        this.septiembreHabilitado = new SimpleBooleanProperty(true);
        this.octubreHabilitado = new SimpleBooleanProperty(true);
        this.noviembreHabilitado = new SimpleBooleanProperty(true);
        this.diciembreHabilitado = new SimpleBooleanProperty(true);
    }
    
    // Getters y Setters para Enero
    public boolean isEnero() { return enero.get(); }
    public BooleanProperty eneroProperty() { return enero; }
    public void setEnero(boolean enero) { this.enero.set(enero); }
    
    public boolean isFebrero() { return febrero.get(); }
    public BooleanProperty febreroProperty() { return febrero; }
    public void setFebrero(boolean febrero) { this.febrero.set(febrero); }
    
    public boolean isMarzo() { return marzo.get(); }
    public BooleanProperty marzoProperty() { return marzo; }
    public void setMarzo(boolean marzo) { this.marzo.set(marzo); }
    
    public boolean isAbril() { return abril.get(); }
    public BooleanProperty abrilProperty() { return abril; }
    public void setAbril(boolean abril) { this.abril.set(abril); }
    
    public boolean isMayo() { return mayo.get(); }
    public BooleanProperty mayoProperty() { return mayo; }
    public void setMayo(boolean mayo) { this.mayo.set(mayo); }
    
    public boolean isJunio() { return junio.get(); }
    public BooleanProperty junioProperty() { return junio; }
    public void setJunio(boolean junio) { this.junio.set(junio); }
    
    public boolean isJulio() { return julio.get(); }
    public BooleanProperty julioProperty() { return julio; }
    public void setJulio(boolean julio) { this.julio.set(julio); }
    
    public boolean isAgosto() { return agosto.get(); }
    public BooleanProperty agostoProperty() { return agosto; }
    public void setAgosto(boolean agosto) { this.agosto.set(agosto); }
    
    public boolean isSeptiembre() { return septiembre.get(); }
    public BooleanProperty septiembreProperty() { return septiembre; }
    public void setSeptiembre(boolean septiembre) { this.septiembre.set(septiembre); }
    
    public boolean isOctubre() { return octubre.get(); }
    public BooleanProperty octubreProperty() { return octubre; }
    public void setOctubre(boolean octubre) { this.octubre.set(octubre); }
    
    public boolean isNoviembre() { return noviembre.get(); }
    public BooleanProperty noviembreProperty() { return noviembre; }
    public void setNoviembre(boolean noviembre) { this.noviembre.set(noviembre); }
    
    public boolean isDiciembre() { return diciembre.get(); }
    public BooleanProperty diciembreProperty() { return diciembre; }
    public void setDiciembre(boolean diciembre) { this.diciembre.set(diciembre); }
    
    // Getters y Setters para habilitación
    public boolean isEneroHabilitado() { return eneroHabilitado.get(); }
    public BooleanProperty eneroHabilitadoProperty() { return eneroHabilitado; }
    public void setEneroHabilitado(boolean habilitado) { this.eneroHabilitado.set(habilitado); }
    
    public boolean isFebreroHabilitado() { return febreroHabilitado.get(); }
    public BooleanProperty febreroHabilitadoProperty() { return febreroHabilitado; }
    public void setFebreroHabilitado(boolean habilitado) { this.febreroHabilitado.set(habilitado); }
    
    public boolean isMarzoHabilitado() { return marzoHabilitado.get(); }
    public BooleanProperty marzoHabilitadoProperty() { return marzoHabilitado; }
    public void setMarzoHabilitado(boolean habilitado) { this.marzoHabilitado.set(habilitado); }
    
    public boolean isAbrilHabilitado() { return abrilHabilitado.get(); }
    public BooleanProperty abrilHabilitadoProperty() { return abrilHabilitado; }
    public void setAbrilHabilitado(boolean habilitado) { this.abrilHabilitado.set(habilitado); }
    
    public boolean isMayoHabilitado() { return mayoHabilitado.get(); }
    public BooleanProperty mayoHabilitadoProperty() { return mayoHabilitado; }
    public void setMayoHabilitado(boolean habilitado) { this.mayoHabilitado.set(habilitado); }
    
    public boolean isJunioHabilitado() { return junioHabilitado.get(); }
    public BooleanProperty junioHabilitadoProperty() { return junioHabilitado; }
    public void setJunioHabilitado(boolean habilitado) { this.junioHabilitado.set(habilitado); }
    
    public boolean isJulioHabilitado() { return julioHabilitado.get(); }
    public BooleanProperty julioHabilitadoProperty() { return julioHabilitado; }
    public void setJulioHabilitado(boolean habilitado) { this.julioHabilitado.set(habilitado); }
    
    public boolean isAgostoHabilitado() { return agostoHabilitado.get(); }
    public BooleanProperty agostoHabilitadoProperty() { return agostoHabilitado; }
    public void setAgostoHabilitado(boolean habilitado) { this.agostoHabilitado.set(habilitado); }
    
    public boolean isSeptiembreHabilitado() { return septiembreHabilitado.get(); }
    public BooleanProperty septiembreHabilitadoProperty() { return septiembreHabilitado; }
    public void setSeptiembreHabilitado(boolean habilitado) { this.septiembreHabilitado.set(habilitado); }
    
    public boolean isOctubreHabilitado() { return octubreHabilitado.get(); }
    public BooleanProperty octubreHabilitadoProperty() { return octubreHabilitado; }
    public void setOctubreHabilitado(boolean habilitado) { this.octubreHabilitado.set(habilitado); }
    
    public boolean isNoviembreHabilitado() { return noviembreHabilitado.get(); }
    public BooleanProperty noviembreHabilitadoProperty() { return noviembreHabilitado; }
    public void setNoviembreHabilitado(boolean habilitado) { this.noviembreHabilitado.set(habilitado); }
    
    public boolean isDiciembreHabilitado() { return diciembreHabilitado.get(); }
    public BooleanProperty diciembreHabilitadoProperty() { return diciembreHabilitado; }
    public void setDiciembreHabilitado(boolean habilitado) { this.diciembreHabilitado.set(habilitado); }
    
    /**
     * Obtiene el valor de un mes específico por su nombre
     */
    public boolean getMesValue(String mes) {
        switch (mes.toLowerCase()) {
            case "enero": return isEnero();
            case "febrero": return isFebrero();
            case "marzo": return isMarzo();
            case "abril": return isAbril();
            case "mayo": return isMayo();
            case "junio": return isJunio();
            case "julio": return isJulio();
            case "agosto": return isAgosto();
            case "septiembre": return isSeptiembre();
            case "octubre": return isOctubre();
            case "noviembre": return isNoviembre();
            case "diciembre": return isDiciembre();
            default: return false;
        }
    }
    
    /**
     * Establece el valor de un mes específico por su nombre
     */
    public void setMesValue(String mes, boolean value) {
        switch (mes.toLowerCase()) {
            case "enero": setEnero(value); break;
            case "febrero": setFebrero(value); break;
            case "marzo": setMarzo(value); break;
            case "abril": setAbril(value); break;
            case "mayo": setMayo(value); break;
            case "junio": setJunio(value); break;
            case "julio": setJulio(value); break;
            case "agosto": setAgosto(value); break;
            case "septiembre": setSeptiembre(value); break;
            case "octubre": setOctubre(value); break;
            case "noviembre": setNoviembre(value); break;
            case "diciembre": setDiciembre(value); break;
        }
    }
    
    /**
     * Obtiene si un mes está habilitado por su nombre
     */
    public boolean isMesHabilitado(String mes) {
        switch (mes.toLowerCase()) {
            case "enero": return isEneroHabilitado();
            case "febrero": return isFebreroHabilitado();
            case "marzo": return isMarzoHabilitado();
            case "abril": return isAbrilHabilitado();
            case "mayo": return isMayoHabilitado();
            case "junio": return isJunioHabilitado();
            case "julio": return isJulioHabilitado();
            case "agosto": return isAgostoHabilitado();
            case "septiembre": return isSeptiembreHabilitado();
            case "octubre": return isOctubreHabilitado();
            case "noviembre": return isNoviembreHabilitado();
            case "diciembre": return isDiciembreHabilitado();
            default: return false;
        }
    }
    
    /**
     * Establece si un mes está habilitado por su nombre
     */
    public void setMesHabilitado(String mes, boolean habilitado) {
        switch (mes.toLowerCase()) {
            case "enero": setEneroHabilitado(habilitado); break;
            case "febrero": setFebreroHabilitado(habilitado); break;
            case "marzo": setMarzoHabilitado(habilitado); break;
            case "abril": setAbrilHabilitado(habilitado); break;
            case "mayo": setMayoHabilitado(habilitado); break;
            case "junio": setJunioHabilitado(habilitado); break;
            case "julio": setJulioHabilitado(habilitado); break;
            case "agosto": setAgostoHabilitado(habilitado); break;
            case "septiembre": setSeptiembreHabilitado(habilitado); break;
            case "octubre": setOctubreHabilitado(habilitado); break;
            case "noviembre": setNoviembreHabilitado(habilitado); break;
            case "diciembre": setDiciembreHabilitado(habilitado); break;
        }
    }
} 