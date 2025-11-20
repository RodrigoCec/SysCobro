package com.mycompany.controllers;

import com.mycompany.models.EstadoPagos;
import com.mycompany.components.CheckBoxTableCellPersonalizada;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.function.Consumer;

public class MesesTableController {
    
    private TableView<EstadoPagos> mesesTable;
    private TableColumn<EstadoPagos, Boolean> eneroColumn;
    private TableColumn<EstadoPagos, Boolean> febreroColumn;
    private TableColumn<EstadoPagos, Boolean> marzoColumn;
    private TableColumn<EstadoPagos, Boolean> abrilColumn;
    private TableColumn<EstadoPagos, Boolean> mayoColumn;
    private TableColumn<EstadoPagos, Boolean> junioColumn;
    private TableColumn<EstadoPagos, Boolean> julioColumn;
    private TableColumn<EstadoPagos, Boolean> agostoColumn;
    private TableColumn<EstadoPagos, Boolean> septiembreColumn;
    private TableColumn<EstadoPagos, Boolean> octubreColumn;
    private TableColumn<EstadoPagos, Boolean> noviembreColumn;
    private TableColumn<EstadoPagos, Boolean> diciembreColumn;
    
    private ObservableList<EstadoPagos> estadoPagos = FXCollections.observableArrayList();
    private Consumer<EstadoPagos> onCalculadoraUpdate;
    
    public MesesTableController() {
        // Constructor vacío
    }
    
    /**
     * Configura las referencias FXML
     */
    public void setReferenciasFXML(TableView<EstadoPagos> mesesTable,
                                  TableColumn<EstadoPagos, Boolean> eneroColumn,
                                  TableColumn<EstadoPagos, Boolean> febreroColumn,
                                  TableColumn<EstadoPagos, Boolean> marzoColumn,
                                  TableColumn<EstadoPagos, Boolean> abrilColumn,
                                  TableColumn<EstadoPagos, Boolean> mayoColumn,
                                  TableColumn<EstadoPagos, Boolean> junioColumn,
                                  TableColumn<EstadoPagos, Boolean> julioColumn,
                                  TableColumn<EstadoPagos, Boolean> agostoColumn,
                                  TableColumn<EstadoPagos, Boolean> septiembreColumn,
                                  TableColumn<EstadoPagos, Boolean> octubreColumn,
                                  TableColumn<EstadoPagos, Boolean> noviembreColumn,
                                  TableColumn<EstadoPagos, Boolean> diciembreColumn) {
        
        this.mesesTable = mesesTable;
        this.eneroColumn = eneroColumn;
        this.febreroColumn = febreroColumn;
        this.marzoColumn = marzoColumn;
        this.abrilColumn = abrilColumn;
        this.mayoColumn = mayoColumn;
        this.junioColumn = junioColumn;
        this.julioColumn = julioColumn;
        this.agostoColumn = agostoColumn;
        this.septiembreColumn = septiembreColumn;
        this.octubreColumn = octubreColumn;
        this.noviembreColumn = noviembreColumn;
        this.diciembreColumn = diciembreColumn;
        
        configurarTabla();
    }
    
    /**
     * Configura la tabla de meses
     */
    private void configurarTabla() {
        // Configurar columnas
        eneroColumn.setCellValueFactory(new PropertyValueFactory<>("enero"));
        febreroColumn.setCellValueFactory(new PropertyValueFactory<>("febrero"));
        marzoColumn.setCellValueFactory(new PropertyValueFactory<>("marzo"));
        abrilColumn.setCellValueFactory(new PropertyValueFactory<>("abril"));
        mayoColumn.setCellValueFactory(new PropertyValueFactory<>("mayo"));
        junioColumn.setCellValueFactory(new PropertyValueFactory<>("junio"));
        julioColumn.setCellValueFactory(new PropertyValueFactory<>("julio"));
        agostoColumn.setCellValueFactory(new PropertyValueFactory<>("agosto"));
        septiembreColumn.setCellValueFactory(new PropertyValueFactory<>("septiembre"));
        octubreColumn.setCellValueFactory(new PropertyValueFactory<>("octubre"));
        noviembreColumn.setCellValueFactory(new PropertyValueFactory<>("noviembre"));
        diciembreColumn.setCellValueFactory(new PropertyValueFactory<>("diciembre"));
        
        // Configurar cell factories personalizadas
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
        
        // Configurar la tabla
        mesesTable.setItems(estadoPagos);
    }
    
    /**
     * Establece el callback para cuando se actualiza la calculadora
     */
    public void setOnCalculadoraUpdate(Consumer<EstadoPagos> callback) {
        this.onCalculadoraUpdate = callback;
    }
    
    /**
     * Carga los datos de estado de pagos
     */
    public void cargarEstadoPagos(EstadoPagos estadoPagos) {
        this.estadoPagos.clear();
        this.estadoPagos.add(estadoPagos);
        
        // Configurar listeners para actualizar la calculadora
        agregarListenersMeses(estadoPagos);
    }
    
    /**
     * Agrega listeners a las propiedades de los meses
     */
    private void agregarListenersMeses(EstadoPagos estadoPago) {
        // Listeners para cada mes
        estadoPago.eneroProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.febreroProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.marzoProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.abrilProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.mayoProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.junioProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.julioProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.agostoProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.septiembreProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.octubreProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.noviembreProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
        
        estadoPago.diciembreProperty().addListener((obs, oldVal, newVal) -> {
            if (onCalculadoraUpdate != null) {
                onCalculadoraUpdate.accept(estadoPago);
            }
        });
    }
    
    /**
     * Limpia la tabla
     */
    public void limpiarTabla() {
        estadoPagos.clear();
    }
    
    /**
     * Obtiene el estado de pagos actual
     */
    public EstadoPagos getEstadoPagosActual() {
        if (!estadoPagos.isEmpty()) {
            return estadoPagos.get(0);
        }
        return null;
    }
} 