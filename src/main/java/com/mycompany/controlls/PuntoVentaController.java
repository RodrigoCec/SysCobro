package com.mycompany.controlls;

import com.mycompany.models.Usuario;
import com.mycompany.models.TransaccionPago;
import com.mycompany.services.PuntoVentaService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.DoubleProperty;
import javafx.application.Platform;
import javafx.scene.layout.VBox;
import java.net.URL;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;
import java.time.format.DateTimeFormatter;

public class PuntoVentaController implements Initializable {
    
    @FXML private TextField buscarField;
    @FXML private Button buscarButton;
    
    @FXML private Label nombreLabel;
    @FXML private Label identificadorLabel;
    @FXML private Label sectorLabel;
    @FXML private Label estadoPagosLabel;
    @FXML private Label mesesPendientesLabel;
    
    @FXML private TableView<EstadoPagos> mesesTable;
    // Columnas para checkboxes
    @FXML private TableColumn<EstadoPagos, Boolean> eneroColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> febreroColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> marzoColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> abrilColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> mayoColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> junioColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> julioColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> agostoColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> septiembreColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> octubreColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> noviembreColumn;
    @FXML private TableColumn<EstadoPagos, Boolean> diciembreColumn;
    
    @FXML private Label mesesSeleccionadosLabel;
    @FXML private Label montoTotalLabel;
    @FXML private TextField montoRecibidoField;
    @FXML private Label cambioLabel;
    
    @FXML private TextArea observacionesArea;
    
    @FXML private Button calcularButton;
    @FXML private Button confirmarButton;
    @FXML private Button limpiarButton;
    
    @FXML private TableView<TransaccionPago> historialTable;
    
    private PuntoVentaService puntoVentaService;
    private Usuario usuarioActual;
    private ObservableList<EstadoPagos> estadoPagos = FXCollections.observableArrayList();
    private ObservableList<TransaccionPago> historialTransacciones = FXCollections.observableArrayList();
    
    // Clase interna para checkbox personalizado que permite deshabilitación
    public class CheckBoxTableCellPersonalizada extends TableCell<EstadoPagos, Boolean> {
        private final CheckBox checkBox;
        private final TableColumn<EstadoPagos, Boolean> column;
        
        public CheckBoxTableCellPersonalizada(TableColumn<EstadoPagos, Boolean> column) {
            this.column = column;
            this.checkBox = new CheckBox();
            
            // Configurar el checkbox con tamaño más grande
            checkBox.setDisable(false);
            checkBox.setStyle("-fx-font-size: 20px; -fx-padding : 10px;");
            
            // Manejar cambios en el checkbox
            checkBox.setOnAction(event -> {
                EstadoPagos item = getTableRow().getItem();
                if (item != null) {
                    // Verificar si el mes está habilitado antes de permitir cambios
                    boolean isHabilitado = isMesHabilitado(item, column);
                    if (isHabilitado) {
                        // Actualizar el valor directamente
                        updateItemValue(item, checkBox.isSelected());
                    } else {
                        // Si no está habilitado, revertir el cambio
                        checkBox.setSelected(!checkBox.isSelected());
                    }
                }
            });
        }
        
        private boolean isMesHabilitado(EstadoPagos item, TableColumn<EstadoPagos, Boolean> column) {
            if (column == eneroColumn) return item.isEneroHabilitado();
            if (column == febreroColumn) return item.isFebreroHabilitado();
            if (column == marzoColumn) return item.isMarzoHabilitado();
            if (column == abrilColumn) return item.isAbrilHabilitado();
            if (column == mayoColumn) return item.isMayoHabilitado();
            if (column == junioColumn) return item.isJunioHabilitado();
            if (column == julioColumn) return item.isJulioHabilitado();
            if (column == agostoColumn) return item.isAgostoHabilitado();
            if (column == septiembreColumn) return item.isSeptiembreHabilitado();
            if (column == octubreColumn) return item.isOctubreHabilitado();
            if (column == noviembreColumn) return item.isNoviembreHabilitado();
            if (column == diciembreColumn) return item.isDiciembreHabilitado();
            return true;
        }
        
        private void updateItemValue(EstadoPagos item, boolean value) {
            if (column == eneroColumn) item.setEnero(value);
            else if (column == febreroColumn) item.setFebrero(value);
            else if (column == marzoColumn) item.setMarzo(value);
            else if (column == abrilColumn) item.setAbril(value);
            else if (column == mayoColumn) item.setMayo(value);
            else if (column == junioColumn) item.setJunio(value);
            else if (column == julioColumn) item.setJulio(value);
            else if (column == agostoColumn) item.setAgosto(value);
            else if (column == septiembreColumn) item.setSeptiembre(value);
            else if (column == octubreColumn) item.setOctubre(value);
            else if (column == noviembreColumn) item.setNoviembre(value);
            else if (column == diciembreColumn) item.setDiciembre(value);
            
            // Actualizar la calculadora
            actualizarCalculadora();
        }
        
        @Override
        protected void updateItem(Boolean item, boolean empty) {
            super.updateItem(item, empty);
            
            if (empty || item == null) {
                setGraphic(null);
            } else {
                EstadoPagos estadoPago = getTableRow().getItem();
                if (estadoPago != null) {
                    // Configurar el estado del checkbox
                    checkBox.setSelected(item);
                    
                    // Configurar si está habilitado o no
                    boolean isHabilitado = isMesHabilitado(estadoPago, column);
                    checkBox.setDisable(!isHabilitado);
                    
                    // Cambiar el estilo visual
                    if (!isHabilitado) {
                        checkBox.setStyle("-fx-font-size: 20px; -fx-padding: 10px; -fx-opacity: 0.5;");
                    } else {
                        checkBox.setStyle("-fx-font-size: 20px; -fx-padding: 10px;");
                    }
                    
                    setGraphic(checkBox);
                } else {
                    setGraphic(null);
                }
            }
        }
    }
    
    // Clase interna para representar el estado de pagos horizontal
    public static class EstadoPagos {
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
        
        // Propiedades para controlar si los meses están habilitados (tienen checkbox)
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
        
        // Propiedades para selección de meses (checkboxes)
        private final BooleanProperty eneroSeleccionado;
        private final BooleanProperty febreroSeleccionado;
        private final BooleanProperty marzoSeleccionado;
        private final BooleanProperty abrilSeleccionado;
        private final BooleanProperty mayoSeleccionado;
        private final BooleanProperty junioSeleccionado;
        private final BooleanProperty julioSeleccionado;
        private final BooleanProperty agostoSeleccionado;
        private final BooleanProperty septiembreSeleccionado;
        private final BooleanProperty octubreSeleccionado;
        private final BooleanProperty noviembreSeleccionado;
        private final BooleanProperty diciembreSeleccionado;
        
        public EstadoPagos() {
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
            
            // Inicializar como habilitados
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
            
            // Inicializar propiedades de selección
            this.eneroSeleccionado = new SimpleBooleanProperty(false);
            this.febreroSeleccionado = new SimpleBooleanProperty(false);
            this.marzoSeleccionado = new SimpleBooleanProperty(false);
            this.abrilSeleccionado = new SimpleBooleanProperty(false);
            this.mayoSeleccionado = new SimpleBooleanProperty(false);
            this.junioSeleccionado = new SimpleBooleanProperty(false);
            this.julioSeleccionado = new SimpleBooleanProperty(false);
            this.agostoSeleccionado = new SimpleBooleanProperty(false);
            this.septiembreSeleccionado = new SimpleBooleanProperty(false);
            this.octubreSeleccionado = new SimpleBooleanProperty(false);
            this.noviembreSeleccionado = new SimpleBooleanProperty(false);
            this.diciembreSeleccionado = new SimpleBooleanProperty(false);
        }
        
        // Getters y Setters para cada mes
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
        
        // Getters y Setters para propiedades de habilitación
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
        
        // Getters y Setters para propiedades de selección
        public boolean isEneroSeleccionado() { return eneroSeleccionado.get(); }
        public BooleanProperty eneroSeleccionadoProperty() { return eneroSeleccionado; }
        public void setEneroSeleccionado(boolean seleccionado) { this.eneroSeleccionado.set(seleccionado); }
        
        public boolean isFebreroSeleccionado() { return febreroSeleccionado.get(); }
        public BooleanProperty febreroSeleccionadoProperty() { return febreroSeleccionado; }
        public void setFebreroSeleccionado(boolean seleccionado) { this.febreroSeleccionado.set(seleccionado); }
        
        public boolean isMarzoSeleccionado() { return marzoSeleccionado.get(); }
        public BooleanProperty marzoSeleccionadoProperty() { return marzoSeleccionado; }
        public void setMarzoSeleccionado(boolean seleccionado) { this.marzoSeleccionado.set(seleccionado); }
        
        public boolean isAbrilSeleccionado() { return abrilSeleccionado.get(); }
        public BooleanProperty abrilSeleccionadoProperty() { return abrilSeleccionado; }
        public void setAbrilSeleccionado(boolean seleccionado) { this.abrilSeleccionado.set(seleccionado); }
        
        public boolean isMayoSeleccionado() { return mayoSeleccionado.get(); }
        public BooleanProperty mayoSeleccionadoProperty() { return mayoSeleccionado; }
        public void setMayoSeleccionado(boolean seleccionado) { this.mayoSeleccionado.set(seleccionado); }
        
        public boolean isJunioSeleccionado() { return junioSeleccionado.get(); }
        public BooleanProperty junioSeleccionadoProperty() { return junioSeleccionado; }
        public void setJunioSeleccionado(boolean seleccionado) { this.junioSeleccionado.set(seleccionado); }
        
        public boolean isJulioSeleccionado() { return julioSeleccionado.get(); }
        public BooleanProperty julioSeleccionadoProperty() { return julioSeleccionado; }
        public void setJulioSeleccionado(boolean seleccionado) { this.julioSeleccionado.set(seleccionado); }
        
        public boolean isAgostoSeleccionado() { return agostoSeleccionado.get(); }
        public BooleanProperty agostoSeleccionadoProperty() { return agostoSeleccionado; }
        public void setAgostoSeleccionado(boolean seleccionado) { this.agostoSeleccionado.set(seleccionado); }
        
        public boolean isSeptiembreSeleccionado() { return septiembreSeleccionado.get(); }
        public BooleanProperty septiembreSeleccionadoProperty() { return septiembreSeleccionado; }
        public void setSeptiembreSeleccionado(boolean seleccionado) { this.septiembreSeleccionado.set(seleccionado); }
        
        public boolean isOctubreSeleccionado() { return octubreSeleccionado.get(); }
        public BooleanProperty octubreSeleccionadoProperty() { return octubreSeleccionado; }
        public void setOctubreSeleccionado(boolean seleccionado) { this.octubreSeleccionado.set(seleccionado); }
        
        public boolean isNoviembreSeleccionado() { return noviembreSeleccionado.get(); }
        public BooleanProperty noviembreSeleccionadoProperty() { return noviembreSeleccionado; }
        public void setNoviembreSeleccionado(boolean seleccionado) { this.noviembreSeleccionado.set(seleccionado); }
        
        public boolean isDiciembreSeleccionado() { return diciembreSeleccionado.get(); }
        public BooleanProperty diciembreSeleccionadoProperty() { return diciembreSeleccionado; }
        public void setDiciembreSeleccionado(boolean seleccionado) { this.diciembreSeleccionado.set(seleccionado); }
    }
    
    // Clase interna para representar un mes de pago (mantener para compatibilidad)
    public static class MesPago {
        private final BooleanProperty seleccionado;
        private final StringProperty mes;
        private final StringProperty estado;
        private final DoubleProperty monto;
        private final int periodoId;
        
        public MesPago(int periodoId, String mes, String estado, double monto) {
            this.periodoId = periodoId;
            this.seleccionado = new SimpleBooleanProperty(false);
            this.mes = new SimpleStringProperty(mes);
            this.estado = new SimpleStringProperty(estado);
            this.monto = new SimpleDoubleProperty(monto);
        }
        
        // Getters y Setters
        public boolean isSeleccionado() { return seleccionado.get(); }
        public BooleanProperty seleccionadoProperty() { return seleccionado; }
        public void setSeleccionado(boolean seleccionado) { this.seleccionado.set(seleccionado); }
        
        public String getMes() { return mes.get(); }
        public StringProperty mesProperty() { return mes; }
        public void setMes(String mes) { this.mes.set(mes); }
        
        public String getEstado() { return estado.get(); }
        public StringProperty estadoProperty() { return estado; }
        public void setEstado(String estado) { this.estado.set(estado); }
        
        public double getMonto() { return monto.get(); }
        public DoubleProperty montoProperty() { return monto; }
        public void setMonto(double monto) { this.monto.set(monto); }
        
        public int getPeriodoId() { return periodoId; }
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("PuntoVentaController inicializado correctamente");
        puntoVentaService = new PuntoVentaService();
        
        // Verificar y crear tablas necesarias
        puntoVentaService.verificarTablas();
        
        // Inicializar valores con formato de moneda
        montoTotalLabel.setText("$0.00");
        cambioLabel.setText("$0.00");
        
        configurarTablaMeses();
        configurarTablaHistorial();
        configurarEventos();
    }
    
    private void configurarTablaMeses() {
        // Configurar columnas de checkboxes
        eneroColumn.setCellValueFactory(cellData -> cellData.getValue().eneroProperty());
        febreroColumn.setCellValueFactory(cellData -> cellData.getValue().febreroProperty());
        marzoColumn.setCellValueFactory(cellData -> cellData.getValue().marzoProperty());
        abrilColumn.setCellValueFactory(cellData -> cellData.getValue().abrilProperty());
        mayoColumn.setCellValueFactory(cellData -> cellData.getValue().mayoProperty());
        junioColumn.setCellValueFactory(cellData -> cellData.getValue().junioProperty());
        julioColumn.setCellValueFactory(cellData -> cellData.getValue().julioProperty());
        agostoColumn.setCellValueFactory(cellData -> cellData.getValue().agostoProperty());
        septiembreColumn.setCellValueFactory(cellData -> cellData.getValue().septiembreProperty());
        octubreColumn.setCellValueFactory(cellData -> cellData.getValue().octubreProperty());
        noviembreColumn.setCellValueFactory(cellData -> cellData.getValue().noviembreProperty());
        diciembreColumn.setCellValueFactory(cellData -> cellData.getValue().diciembreProperty());
        
        // Configurar checkboxes personalizados
        eneroColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(eneroColumn));
        febreroColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(febreroColumn));
        marzoColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(marzoColumn));
        abrilColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(abrilColumn));
        mayoColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(mayoColumn));
        junioColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(junioColumn));
        julioColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(julioColumn));
        agostoColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(agostoColumn));
        septiembreColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(septiembreColumn));
        octubreColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(octubreColumn));
        noviembreColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(noviembreColumn));
        diciembreColumn.setCellFactory(column -> new CheckBoxTableCellPersonalizada(diciembreColumn));
        
        mesesTable.setItems(estadoPagos);
        mesesTable.setEditable(true);
    }
    
    private void configurarTablaHistorial() {
        // Configurar columnas del historial
        TableColumn<TransaccionPago, String> fechaColumn = new TableColumn<>("Fecha");
        fechaColumn.setCellValueFactory(cellData -> {
            String fecha = cellData.getValue().getFechaTransaccion()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            return new SimpleStringProperty(fecha);
        });
        fechaColumn.setPrefWidth(150);
        
        TableColumn<TransaccionPago, Double> montoTotalColumn = new TableColumn<>("Total");
        montoTotalColumn.setCellValueFactory(cellData -> cellData.getValue().montoTotalProperty().asObject());
        montoTotalColumn.setPrefWidth(100);
        
        TableColumn<TransaccionPago, Double> montoRecibidoColumn = new TableColumn<>("Recibido");
        montoRecibidoColumn.setCellValueFactory(cellData -> cellData.getValue().montoRecibidoProperty().asObject());
        montoRecibidoColumn.setPrefWidth(100);
        
        TableColumn<TransaccionPago, Double> cambioColumn = new TableColumn<>("Cambio");
        cambioColumn.setCellValueFactory(cellData -> cellData.getValue().cambioProperty().asObject());
        cambioColumn.setPrefWidth(100);
        
        TableColumn<TransaccionPago, String> mesesPagadosColumn = new TableColumn<>("Meses Pagados");
        mesesPagadosColumn.setCellValueFactory(cellData -> cellData.getValue().mesesPagadosProperty());
        mesesPagadosColumn.setPrefWidth(200);
        
        // Limpiar columnas existentes y agregar las nuevas
        historialTable.getColumns().clear();
        historialTable.getColumns().addAll(fechaColumn, montoTotalColumn, montoRecibidoColumn, cambioColumn, mesesPagadosColumn);
        historialTable.setItems(historialTransacciones);
    }
    
    private void configurarEventos() {
        // Escuchar cambios en la selección de meses
        estadoPagos.addListener((javafx.collections.ListChangeListener.Change<? extends EstadoPagos> c) -> {
            actualizarCalculadora();
        });
        
        // Escuchar cambios en el monto recibido
        montoRecibidoField.textProperty().addListener((observable, oldValue, newValue) -> {
            calcularCambio();
        });
        
        // Configurar evento Enter en el campo de búsqueda
        buscarField.setOnKeyPressed(event -> {
            if (event.getCode() == javafx.scene.input.KeyCode.ENTER) {
                buscarUsuario();
            }
        });
    }
    
    @FXML
    private void buscarUsuario() {
        System.out.println("=== BUSCANDO USUARIO ===");
        
        String busqueda = buscarField.getText().trim();
        System.out.println("Búsqueda: " + busqueda);
        
        if (busqueda.isEmpty()) {
            mostrarError("Error", "Por favor ingrese un identificador o nombre");
            return;
        }
        
        // Intentar buscar por identificador primero
        Usuario usuario = puntoVentaService.buscarUsuario(busqueda);
        
        // Si no se encuentra por identificador, buscar por nombre
        if (usuario == null) {
            List<Usuario> usuarios = puntoVentaService.buscarUsuariosPorNombre(busqueda);
            
            if (usuarios.isEmpty()) {
                usuario = null;
            } else if (usuarios.size() == 1) {
                usuario = usuarios.get(0);
            } else {
                // Múltiples usuarios encontrados, mostrar diálogo de selección
                usuario = mostrarDialogoSeleccionUsuario(usuarios);
            }
        }
        
        System.out.println("Usuario encontrado: " + (usuario != null ? "SÍ" : "NO"));
        
        if (usuario != null) {
            System.out.println("ID del usuario: " + usuario.getUsuarioId());
            System.out.println("Nombre: " + usuario.getNombre() + " " + usuario.getApellidoPaterno());
            
            usuarioActual = usuario;
            mostrarInformacionUsuario(usuario);
            cargarMesesPago(usuario.getUsuarioId());
            cargarHistorialTransacciones(usuario.getUsuarioId());
        } else {
            mostrarError("Usuario no encontrado", "No se encontró un usuario con el identificador o nombre: " + busqueda);
        }
        
        System.out.println("=== FIN BÚSQUEDA ===");
    }
    
    private void mostrarInformacionUsuario(Usuario usuario) {
        nombreLabel.setText("Nombre: " + usuario.getNombre() + " " + usuario.getApellidoPaterno() + " " + usuario.getApellidoMaterno());
        identificadorLabel.setText("Numero de Tarjeta: " + usuario.getIdentificador());
        sectorLabel.setText("Sector: " + usuario.getSector());
    }
    
    private void cargarMesesPago(int usuarioId) {
        System.out.println("=== CARGANDO MESES DE PAGO PARA USUARIO: " + usuarioId + " ===");
        
        estadoPagos.clear();
        List<Object[]> pagos = puntoVentaService.obtenerEstadoPagos(usuarioId);
        
        System.out.println("Pagos obtenidos de la base de datos: " + pagos.size());
        
        EstadoPagos estadoPago = new EstadoPagos();
        int mesesPendientes = 0;
        
        for (Object[] pago : pagos) {
            int periodoId = (Integer) pago[0];
            String descripcion = (String) pago[3];
            double montoPagado = (Double) pago[4];
            boolean pagado = (Boolean) pago[5];
            
            // Extraer solo el nombre del mes (Enero, Febrero, etc.)
            String mesCorto = descripcion.split(" ")[0];
            
            if (!pagado) mesesPendientes++;
            
            System.out.println("Periodo: " + periodoId + " - " + mesCorto + " - Estado: " + (pagado ? "Pagado" : "Pendiente"));
            
            // Configurar el estado del mes en la tabla horizontal
            // Los meses pagados se marcan como true pero NO se pueden seleccionar
            switch (periodoId) {
                case 1: 
                    estadoPago.setEnero(pagado); // true si está pagado, false si no
                    estadoPago.setEneroHabilitado(!pagado); // Solo habilitado si NO está pagado
                    break;
                case 2: 
                    estadoPago.setFebrero(pagado); 
                    estadoPago.setFebreroHabilitado(!pagado);
                    break;
                case 3: 
                    estadoPago.setMarzo(pagado); 
                    estadoPago.setMarzoHabilitado(!pagado);
                    break;
                case 4: 
                    estadoPago.setAbril(pagado); 
                    estadoPago.setAbrilHabilitado(!pagado);
                    break;
                case 5: 
                    estadoPago.setMayo(pagado); 
                    estadoPago.setMayoHabilitado(!pagado);
                    break;
                case 6: 
                    estadoPago.setJunio(pagado); 
                    estadoPago.setJunioHabilitado(!pagado);
                    break;
                case 7: 
                    estadoPago.setJulio(pagado); 
                    estadoPago.setJulioHabilitado(!pagado);
                    break;
                case 8: 
                    estadoPago.setAgosto(pagado); 
                    estadoPago.setAgostoHabilitado(!pagado);
                    break;
                case 9: 
                    estadoPago.setSeptiembre(pagado); 
                    estadoPago.setSeptiembreHabilitado(!pagado);
                    break;
                case 10: 
                    estadoPago.setOctubre(pagado); 
                    estadoPago.setOctubreHabilitado(!pagado);
                    break;
                case 11: 
                    estadoPago.setNoviembre(pagado); 
                    estadoPago.setNoviembreHabilitado(!pagado);
                    break;
                case 12: 
                    estadoPago.setDiciembre(pagado); 
                    estadoPago.setDiciembreHabilitado(!pagado);
                    break;
            }
        }
        
        estadoPagos.add(estadoPago);
        
        System.out.println("Meses pendientes: " + mesesPendientes);
        
        estadoPagosLabel.setText("Estado de Pagos: " + (mesesPendientes > 0 ? "Pendiente" : "Al día"));
        mesesPendientesLabel.setText("Meses Pendientes: " + mesesPendientes);
        
        // Agregar listeners a cada mes
        agregarListenersMeses(estadoPago);
        
        System.out.println("=== FIN CARGA DE MESES ===");
    }
    
    private void agregarListenersMeses(EstadoPagos estadoPago) {
        // Agregar listeners a cada mes con validación de habilitación
        estadoPago.eneroProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isEneroHabilitado()) {
                System.out.println("Enero seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                // Si no está habilitado, revertir el cambio
                estadoPago.setEnero(oldValue);
            }
        });
        
        estadoPago.febreroProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isFebreroHabilitado()) {
                System.out.println("Febrero seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setFebrero(oldValue);
            }
        });
        
        estadoPago.marzoProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isMarzoHabilitado()) {
                System.out.println("Marzo seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setMarzo(oldValue);
            }
        });
        
        estadoPago.abrilProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isAbrilHabilitado()) {
                System.out.println("Abril seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setAbril(oldValue);
            }
        });
        
        estadoPago.mayoProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isMayoHabilitado()) {
                System.out.println("Mayo seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setMayo(oldValue);
            }
        });
        
        estadoPago.junioProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isJunioHabilitado()) {
                System.out.println("Junio seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setJunio(oldValue);
            }
        });
        
        estadoPago.julioProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isJulioHabilitado()) {
                System.out.println("Julio seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setJulio(oldValue);
            }
        });
        
        estadoPago.agostoProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isAgostoHabilitado()) {
                System.out.println("Agosto seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setAgosto(oldValue);
            }
        });
        
        estadoPago.septiembreProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isSeptiembreHabilitado()) {
                System.out.println("Septiembre seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setSeptiembre(oldValue);
            }
        });
        
        estadoPago.octubreProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isOctubreHabilitado()) {
                System.out.println("Octubre seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setOctubre(oldValue);
            }
        });
        
        estadoPago.noviembreProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isNoviembreHabilitado()) {
                System.out.println("Noviembre seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setNoviembre(oldValue);
            }
        });
        
        estadoPago.diciembreProperty().addListener((observable, oldValue, newValue) -> {
            if (estadoPago.isDiciembreHabilitado()) {
                System.out.println("Diciembre seleccionado: " + newValue);
                actualizarCalculadora();
            } else {
                estadoPago.setDiciembre(oldValue);
            }
        });
    }
    
    private void cargarHistorialTransacciones(int usuarioId) {
        historialTransacciones.clear();
        List<TransaccionPago> transacciones = puntoVentaService.obtenerHistorialTransacciones(usuarioId);
        historialTransacciones.addAll(transacciones);
    }
    
    private void actualizarCalculadora() {
        System.out.println("=== ACTUALIZANDO CALCULADORA ===");
        
        if (estadoPagos.isEmpty()) return;
        
        EstadoPagos estadoPago = estadoPagos.get(0);
        int mesesSeleccionados = 0;
        double montoTotal = 0.0;
        
        // Contar meses seleccionados (solo los habilitados)
        if (estadoPago.isEnero() && estadoPago.isEneroHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Enero seleccionado: $60.0"); }
        if (estadoPago.isFebrero() && estadoPago.isFebreroHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Febrero seleccionado: $60.0"); }
        if (estadoPago.isMarzo() && estadoPago.isMarzoHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Marzo seleccionado: $60.0"); }
        if (estadoPago.isAbril() && estadoPago.isAbrilHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Abril seleccionado: $60.0"); }
        if (estadoPago.isMayo() && estadoPago.isMayoHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Mayo seleccionado: $60.0"); }
        if (estadoPago.isJunio() && estadoPago.isJunioHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Junio seleccionado: $60.0"); }
        if (estadoPago.isJulio() && estadoPago.isJulioHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Julio seleccionado: $60.0"); }
        if (estadoPago.isAgosto() && estadoPago.isAgostoHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Agosto seleccionado: $60.0"); }
        if (estadoPago.isSeptiembre() && estadoPago.isSeptiembreHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Septiembre seleccionado: $60.0"); }
        if (estadoPago.isOctubre() && estadoPago.isOctubreHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Octubre seleccionado: $60.0"); }
        if (estadoPago.isNoviembre() && estadoPago.isNoviembreHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Noviembre seleccionado: $60.0"); }
        if (estadoPago.isDiciembre() && estadoPago.isDiciembreHabilitado()) { mesesSeleccionados++; montoTotal += 60.0; System.out.println("Diciembre seleccionado: $60.0"); }
        
        System.out.println("Total meses seleccionados: " + mesesSeleccionados);
        System.out.println("Monto total: $" + montoTotal);
        
        mesesSeleccionadosLabel.setText(String.valueOf(mesesSeleccionados));
        montoTotalLabel.setText(String.format("$%.2f", montoTotal));
        
        // Habilitar/deshabilitar botón de confirmar
        confirmarButton.setDisable(mesesSeleccionados == 0);
        
        calcularCambio();
        
        System.out.println("=== FIN ACTUALIZACIÓN CALCULADORA ===");
    }
    
    @FXML
    private void calcularCambio() {
        try {
            double montoTotal = Double.parseDouble(montoTotalLabel.getText().replace("$", ""));
            double montoRecibido = Double.parseDouble(montoRecibidoField.getText().isEmpty() ? "0" : montoRecibidoField.getText());
            
            double cambio = puntoVentaService.calcularCambio(montoTotal, montoRecibido);
            cambioLabel.setText(String.format("$%.2f", cambio));
            
            // Cambiar color del cambio
            if (cambio < 0) {
                cambioLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold; -fx-font-size: 16px;");
            } else {
                cambioLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        } catch (NumberFormatException e) {
            cambioLabel.setText("$0.00");
        }
    }
    
    @FXML
    private void confirmarPago() {
        if (usuarioActual == null) {
            mostrarError("Error", "No hay usuario seleccionado");
            return;
        }
        
        // Obtener meses seleccionados
        List<Integer> mesesSeleccionados = new ArrayList<>();
        double montoTotal = 0.0;
        
        if (!estadoPagos.isEmpty()) {
            EstadoPagos estadoPago = estadoPagos.get(0);
            
            if (estadoPago.isEnero() && estadoPago.isEneroHabilitado()) { mesesSeleccionados.add(1); montoTotal += 60.0; }
            if (estadoPago.isFebrero() && estadoPago.isFebreroHabilitado()) { mesesSeleccionados.add(2); montoTotal += 60.0; }
            if (estadoPago.isMarzo() && estadoPago.isMarzoHabilitado()) { mesesSeleccionados.add(3); montoTotal += 60.0; }
            if (estadoPago.isAbril() && estadoPago.isAbrilHabilitado()) { mesesSeleccionados.add(4); montoTotal += 60.0; }
            if (estadoPago.isMayo() && estadoPago.isMayoHabilitado()) { mesesSeleccionados.add(5); montoTotal += 60.0; }
            if (estadoPago.isJunio() && estadoPago.isJunioHabilitado()) { mesesSeleccionados.add(6); montoTotal += 60.0; }
            if (estadoPago.isJulio() && estadoPago.isJulioHabilitado()) { mesesSeleccionados.add(7); montoTotal += 60.0; }
            if (estadoPago.isAgosto() && estadoPago.isAgostoHabilitado()) { mesesSeleccionados.add(8); montoTotal += 60.0; }
            if (estadoPago.isSeptiembre() && estadoPago.isSeptiembreHabilitado()) { mesesSeleccionados.add(9); montoTotal += 60.0; }
            if (estadoPago.isOctubre() && estadoPago.isOctubreHabilitado()) { mesesSeleccionados.add(10); montoTotal += 60.0; }
            if (estadoPago.isNoviembre() && estadoPago.isNoviembreHabilitado()) { mesesSeleccionados.add(11); montoTotal += 60.0; }
            if (estadoPago.isDiciembre() && estadoPago.isDiciembreHabilitado()) { mesesSeleccionados.add(12); montoTotal += 60.0; }
        }
        
        if (mesesSeleccionados.isEmpty()) {
            mostrarError("Error", "No hay meses seleccionados");
            return;
        }
        
        try {
            double montoRecibido = Double.parseDouble(montoRecibidoField.getText());
            double cambio = puntoVentaService.calcularCambio(montoTotal, montoRecibido);
            
            if (cambio < 0) {
                mostrarError("Error", "El monto recibido es insuficiente");
                return;
            }
            
            String observaciones = observacionesArea.getText();
            
            // Confirmar pago
            boolean exito = puntoVentaService.registrarPago(
                usuarioActual.getUsuarioId(),
                mesesSeleccionados,
                montoTotal,
                montoRecibido,
                cambio,
                observaciones
            );
            
            if (exito) {
                mostrarInfo("Pago Exitoso", 
                    String.format("Pago registrado correctamente\nTotal: $%.2f\nRecibido: $%.2f\nCambio: $%.2f", 
                                 montoTotal, montoRecibido, cambio));
                
                // Recargar datos
                cargarMesesPago(usuarioActual.getUsuarioId());
                cargarHistorialTransacciones(usuarioActual.getUsuarioId());
                limpiarCalculadora();
            } else {
                mostrarError("Error", "No se pudo registrar el pago");
            }
            
        } catch (NumberFormatException e) {
            mostrarError("Error", "Monto recibido inválido");
        }
    }
    
    @FXML
    private void limpiarFormulario() {
        buscarField.clear();
        nombreLabel.setText("Nombre: ");
        identificadorLabel.setText("Identificador: ");
        sectorLabel.setText("Sector: ");
        estadoPagosLabel.setText("Estado de Pagos: ");
        mesesPendientesLabel.setText("Meses Pendientes: ");
        estadoPagos.clear();
        historialTransacciones.clear();
        limpiarCalculadora();
        usuarioActual = null;
    }
    
    private void limpiarCalculadora() {
        montoRecibidoField.clear();
        montoTotalLabel.setText("$0.00");
        cambioLabel.setText("$0.00");
        cambioLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        observacionesArea.clear();
        
        // Deseleccionar todos los meses
        if (!estadoPagos.isEmpty()) {
            EstadoPagos estadoPago = estadoPagos.get(0);
            estadoPago.setEnero(false);
            estadoPago.setFebrero(false);
            estadoPago.setMarzo(false);
            estadoPago.setAbril(false);
            estadoPago.setMayo(false);
            estadoPago.setJunio(false);
            estadoPago.setJulio(false);
            estadoPago.setAgosto(false);
            estadoPago.setSeptiembre(false);
            estadoPago.setOctubre(false);
            estadoPago.setNoviembre(false);
            estadoPago.setDiciembre(false);
        }
    }
    
    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    
    private void mostrarInfo(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    
    /**
     * Muestra un diálogo para seleccionar un usuario cuando hay múltiples resultados
     */
    private Usuario mostrarDialogoSeleccionUsuario(List<Usuario> usuarios) {
        // Crear el diálogo
        Dialog<Usuario> dialog = new Dialog<>();
        dialog.setTitle("Seleccionar Usuario");
        dialog.setHeaderText("Se encontraron múltiples usuarios. Selecciona uno:");
        
        // Configurar botones
        ButtonType seleccionarButtonType = new ButtonType("Seleccionar", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelarButtonType = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(seleccionarButtonType, cancelarButtonType);
        
        // Crear la lista de usuarios
        ListView<Usuario> listView = new ListView<>();
        listView.setItems(FXCollections.observableArrayList(usuarios));
        listView.setCellFactory(param -> new ListCell<Usuario>() {
            @Override
            protected void updateItem(Usuario usuario, boolean empty) {
                super.updateItem(usuario, empty);
                if (empty || usuario == null) {
                    setText(null);
                } else {
                    setText(String.format("#%s - %s %s %s (%s)", 
                        usuario.getIdentificador(),
                        usuario.getNombre(),
                        usuario.getApellidoPaterno(),
                        usuario.getApellidoMaterno(),
                        usuario.getSector()));
                }
            }
        });
        
        // Configurar el diálogo
        dialog.getDialogPane().setContent(listView);
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == seleccionarButtonType) {
                return listView.getSelectionModel().getSelectedItem();
            }
            return null;
        });
        
        // Mostrar el diálogo y retornar el resultado
        Optional<Usuario> result = dialog.showAndWait();
        return result.orElse(null);
    }
} 