package com.mycompany.controlls;

import com.mycompany.models.RegistroPago;
import com.mycompany.services.RegistrosPagosService;
import com.mycompany.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.FileChooser;
import javafx.util.StringConverter;
import javafx.util.converter.DoubleStringConverter;
import javafx.util.converter.LocalDateStringConverter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RegistrosPagosController {
    
    @FXML private TextField buscarUsuarioField;
    @FXML private DatePicker fechaDesdePicker;
    @FXML private DatePicker fechaHastaPicker;
    @FXML private Button buscarButton;
    @FXML private Button limpiarButton;
    @FXML private Button exportarButton;
    
    @FXML private Label totalRegistrosLabel;
    @FXML private Label totalMontoLabel;
    @FXML private Label promedioLabel;
    @FXML private Label usuariosUnicosLabel;
    
    @FXML private TableView<RegistroPago> registrosTable;
    @FXML private TableColumn<RegistroPago, String> fechaColumn;
    @FXML private TableColumn<RegistroPago, String> horaColumn;
    @FXML private TableColumn<RegistroPago, String> identificadorColumn;
    @FXML private TableColumn<RegistroPago, String> nombreColumn;
    @FXML private TableColumn<RegistroPago, String> sectorColumn;
    @FXML private TableColumn<RegistroPago, String> mesesPagadosColumn;
    @FXML private TableColumn<RegistroPago, Double> montoPagadoColumn;
    @FXML private TableColumn<RegistroPago, Double> montoRecibidoColumn;
    @FXML private TableColumn<RegistroPago, Double> cambioColumn;
    @FXML private TableColumn<RegistroPago, String> observacionesColumn;
    
    private RegistrosPagosService registrosPagosService;
    private ObservableList<RegistroPago> registrosData;
    
    @FXML
    public void initialize() {
        registrosPagosService = new RegistrosPagosService();
        registrosData = FXCollections.observableArrayList();
        
        configurarTabla();
        configurarEventos();
        cargarRegistrosIniciales();
    }
    
    private void configurarTabla() {
        // Configurar columnas
        fechaColumn.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        horaColumn.setCellValueFactory(new PropertyValueFactory<>("hora"));
        identificadorColumn.setCellValueFactory(new PropertyValueFactory<>("identificador"));
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        sectorColumn.setCellValueFactory(new PropertyValueFactory<>("sector"));
        mesesPagadosColumn.setCellValueFactory(new PropertyValueFactory<>("mesesPagados"));
        montoPagadoColumn.setCellValueFactory(new PropertyValueFactory<>("montoPagado"));
        montoRecibidoColumn.setCellValueFactory(new PropertyValueFactory<>("montoRecibido"));
        cambioColumn.setCellValueFactory(new PropertyValueFactory<>("cambio"));
        observacionesColumn.setCellValueFactory(new PropertyValueFactory<>("observaciones"));
        
        // Configurar formateadores para montos
        StringConverter<Double> doubleConverter = new DoubleStringConverter() {
            @Override
            public String toString(Double value) {
                if (value == null) return "$0.00";
                return String.format("$%.2f", value);
            }
        };
        
        montoPagadoColumn.setCellFactory(TextFieldTableCell.forTableColumn(doubleConverter));
        montoRecibidoColumn.setCellFactory(TextFieldTableCell.forTableColumn(doubleConverter));
        cambioColumn.setCellFactory(TextFieldTableCell.forTableColumn(doubleConverter));
        
        // Configurar la tabla
        registrosTable.setItems(registrosData);
        registrosTable.setPlaceholder(new Label("No hay registros de pagos para mostrar"));
        
        // Configurar selección múltiple
        registrosTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }
    
    private void configurarEventos() {
        // Evento para buscar al presionar Enter
        buscarUsuarioField.setOnKeyPressed(event -> {
            if (event.getCode().toString().equals("ENTER")) {
                buscarRegistros();
            }
        });
        

    }
    
    private void cargarRegistrosIniciales() {
        List<RegistroPago> registros = registrosPagosService.obtenerTodosLosRegistros();
        registrosData.clear();
        registrosData.addAll(registros);
        actualizarEstadisticas();
    }
    
    @FXML
    private void buscarRegistros() {
        try {
            String usuario = buscarUsuarioField.getText().trim();
            LocalDate fechaDesde = fechaDesdePicker.getValue();
            LocalDate fechaHasta = fechaHastaPicker.getValue();
            
            // Verificar si hay al menos un filtro aplicado
            boolean hayFiltros = !usuario.isEmpty() || fechaDesde != null || fechaHasta != null;
            
            List<RegistroPago> registros = registrosPagosService.obtenerRegistrosPagos(
                usuario.isEmpty() ? null : usuario,
                fechaDesde,
                fechaHasta
            );
            
            registrosData.clear();
            registrosData.addAll(registros);
            actualizarEstadisticas();
            
            // Mostrar mensaje informativo sobre los filtros aplicados
            if (hayFiltros) {
                StringBuilder filtrosAplicados = new StringBuilder("Filtros aplicados:\n");
                if (!usuario.isEmpty()) filtrosAplicados.append("• Usuario (identificador exacto o nombre): ").append(usuario).append("\n");
                if (fechaDesde != null) filtrosAplicados.append("• Fecha desde: ").append(fechaDesde).append("\n");
                if (fechaHasta != null) filtrosAplicados.append("• Fecha hasta: ").append(fechaHasta).append("\n");
                filtrosAplicados.append("\nRegistros encontrados: ").append(registros.size());
                
                if (registros.isEmpty()) {
                    AlertUtils.mostrarInfo("Búsqueda", "No se encontraron registros con los filtros especificados.\n\n" + filtrosAplicados.toString());
                } else {
                    AlertUtils.mostrarInfo("Búsqueda", filtrosAplicados.toString());
                }
            } else {
                // Si no hay filtros, mostrar todos los registros
                if (registros.isEmpty()) {
                    AlertUtils.mostrarInfo("Búsqueda", "No hay registros de pagos en la base de datos.");
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtils.mostrarError("Error", "Error al buscar registros: " + e.getMessage());
        }
    }
    
    @FXML
    private void limpiarFiltros() {
        buscarUsuarioField.clear();
        fechaDesdePicker.setValue(null);
        fechaHastaPicker.setValue(null);
        cargarRegistrosIniciales();
    }
    
    @FXML
    private void mostrarTodosRegistros() {
        try {
            List<RegistroPago> registros = registrosPagosService.obtenerTodosLosRegistros();
            registrosData.clear();
            registrosData.addAll(registros);
            actualizarEstadisticas();
            
            if (registros.isEmpty()) {
                AlertUtils.mostrarInfo("Registros", "No hay registros de pagos en la base de datos.");
            } else {
                AlertUtils.mostrarInfo("Registros", "Mostrando todos los registros de pagos (" + registros.size() + " registros).");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtils.mostrarError("Error", "Error al cargar todos los registros: " + e.getMessage());
        }
    }
    
    @FXML
    private void exportarRegistros() {
        if (registrosData.isEmpty()) {
            AlertUtils.mostrarInfo("Exportar", "No hay registros para exportar.");
            return;
        }
        
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Exportar Registros de Pagos");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Archivos CSV", "*.csv")
        );
        fileChooser.setInitialFileName("registros_pagos_" + LocalDate.now() + ".csv");
        
        File file = fileChooser.showSaveDialog(registrosTable.getScene().getWindow());
        
        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                // Escribir encabezados
                writer.write("Fecha,Hora,Identificador,Nombre,Sector,Meses Pagados,Monto Pagado,Monto Recibido,Cambio,Observaciones\n");
                
                // Escribir datos
                for (RegistroPago registro : registrosData) {
                    writer.write(String.format("\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",%.2f,%.2f,%.2f,\"%s\"\n",
                        registro.getFecha(),
                        registro.getHora(),
                        registro.getIdentificador(),
                        registro.getNombreCompleto(),
                        registro.getSector(),
                        registro.getMesesPagados(),
                        registro.getMontoPagado(),
                        registro.getMontoRecibido(),
                        registro.getCambio(),
                        registro.getObservaciones() != null ? registro.getObservaciones().replace("\"", "\"\"") : ""
                    ));
                }
                
                AlertUtils.mostrarInfo("Exportar", 
                    "Registros exportados exitosamente a: " + file.getAbsolutePath());
                
            } catch (IOException e) {
                e.printStackTrace();
                AlertUtils.mostrarError("Error", "Error al exportar registros: " + e.getMessage());
            }
        }
    }
    
    private void actualizarEstadisticas() {
        int totalRegistros = registrosData.size();
        double totalMonto = registrosPagosService.calcularTotalMonto(registrosData);
        double promedio = registrosPagosService.calcularPromedioMonto(registrosData);
        long usuariosUnicos = registrosPagosService.contarUsuariosUnicos(registrosData);
        
        totalRegistrosLabel.setText("Total de Registros: " + totalRegistros);
        totalMontoLabel.setText(String.format("Monto Total: $%.2f", totalMonto));
        promedioLabel.setText(String.format("Promedio por Pago: $%.2f", promedio));
        usuariosUnicosLabel.setText("Usuarios Únicos: " + usuariosUnicos);
    }
} 