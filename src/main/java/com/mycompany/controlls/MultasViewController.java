package com.mycompany.controlls;

import com.mycompany.models.Multa;
import com.mycompany.services.MultaService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.application.Platform;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.binding.Bindings;

public class MultasViewController implements Initializable {
    
    @FXML private TableView<Multa> multasTable;
    @FXML private TableColumn<Multa, Number> enumeradoColumn;
    @FXML private TableColumn<Multa, String> identificadorColumn;
    @FXML private TableColumn<Multa, String> nombreColumn;
    @FXML private TableColumn<Multa, String> apellidoPaternoColumn;
    @FXML private TableColumn<Multa, String> apellidoMaternoColumn;
    @FXML private TableColumn<Multa, String> sectorColumn;
    @FXML private TableColumn<Multa, Number> mesesSinPagarColumn;
    @FXML private TableColumn<Multa, String> mesesAtrasadosColumn;
    @FXML private TableColumn<Multa, Number> montoMultaColumn;
    
    @FXML private TextField busquedaTextField;
    @FXML private Button refrescarButton;
    
    @FXML private Label totalMultasLabel;
    @FXML private Label usuariosConMultasLabel;
    @FXML private Label promedioMultaLabel;
    
    private ObservableList<Multa> multas = FXCollections.observableArrayList();
    private FilteredList<Multa> multasFiltradas;
    private SortedList<Multa> multasOrdenadas;
    
    private MultaService multaService;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("MultasViewController inicializado correctamente");
        
        multaService = new MultaService();
        
        configurarColumnas();
        configurarFiltros();
        cargarMultas();
        actualizarEstadisticas();
    }
    
    private void configurarColumnas() {
        // Columna enumerada
        enumeradoColumn.setCellValueFactory(cellData -> 
            Bindings.createIntegerBinding(() -> 
                multasTable.getItems().indexOf(cellData.getValue()) + 1
            )
        );
        
        // Columnas de datos
        identificadorColumn.setCellValueFactory(new PropertyValueFactory<>("identificador"));
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        apellidoPaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoPaterno"));
        apellidoMaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoMaterno"));
        sectorColumn.setCellValueFactory(new PropertyValueFactory<>("sector"));
        mesesSinPagarColumn.setCellValueFactory(new PropertyValueFactory<>("mesesSinPagar"));
        mesesAtrasadosColumn.setCellValueFactory(new PropertyValueFactory<>("mesesAtrasados"));
        montoMultaColumn.setCellValueFactory(new PropertyValueFactory<>("montoMulta"));
        
        // Hacer la tabla ordenable
        multasTable.setEditable(false);
    }
    
    private void configurarFiltros() {
        // Crear lista filtrada
        multasFiltradas = new FilteredList<>(multas, p -> true);
        
        // Configurar filtro de búsqueda
        busquedaTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            aplicarFiltros();
        });
        
        // Crear lista ordenada y vincularla a la tabla
        multasOrdenadas = new SortedList<>(multasFiltradas);
        multasOrdenadas.comparatorProperty().bind(multasTable.comparatorProperty());
        multasTable.setItems(multasOrdenadas);
    }
    
    private void aplicarFiltros() {
        multasFiltradas.setPredicate(multa -> {
            String textoBusqueda = busquedaTextField.getText().toLowerCase();
            
            if (textoBusqueda.isEmpty()) {
                return true;
            }
            
            return (multa.getIdentificador() != null && multa.getIdentificador().toLowerCase().contains(textoBusqueda)) ||
                   (multa.getNombre() != null && multa.getNombre().toLowerCase().contains(textoBusqueda)) ||
                   (multa.getApellidoPaterno() != null && multa.getApellidoPaterno().toLowerCase().contains(textoBusqueda)) ||
                   (multa.getApellidoMaterno() != null && multa.getApellidoMaterno().toLowerCase().contains(textoBusqueda)) ||
                   (multa.getSector() != null && multa.getSector().toLowerCase().contains(textoBusqueda));
        });
    }
    
    public void cargarMultas() {
        System.out.println("=== INICIANDO CARGA DE MULTAS ===");
        
        multas.clear();
        System.out.println("Lista de multas limpiada");
        
        List<Multa> multasDetectadas = multaService.detectarMultas();
        System.out.println("Multas detectadas: " + multasDetectadas.size());
        
        // Mostrar detalles de cada multa detectada
        for (Multa multa : multasDetectadas) {
            System.out.println("Multa: " + multa.getNombre() + " " + multa.getApellidoPaterno() + 
                             " - Meses sin pagar: " + multa.getMesesSinPagar() + 
                             " - Monto: $" + multa.getMontoMulta());
        }
        
        multas.addAll(multasDetectadas);
        System.out.println("Multas agregadas a la lista observable: " + multas.size());
        
        // Actualizar estadísticas
        actualizarEstadisticas();
        
        System.out.println("=== FIN CARGA DE MULTAS ===");
    }
    
    private void actualizarEstadisticas() {
        double[] estadisticas = multaService.obtenerEstadisticasMultas();
        
        Platform.runLater(() -> {
            totalMultasLabel.setText(String.format("Total Multas: $%d", (int) estadisticas[0]));
            usuariosConMultasLabel.setText(String.format("Usuarios con Multas: %d", (int) estadisticas[1]));
            promedioMultaLabel.setText(String.format("Promedio por Usuario: $%.0f", estadisticas[2]));
        });
    }
    
    @FXML
    private void refrescarMultas() {
        System.out.println("Refrescando multas...");
        cargarMultas();
        
        // Mostrar mensaje de confirmación
        mostrarInfo("Multas Actualizadas", 
                   String.format("Se han detectado %d usuarios con multas por un total de $%d", 
                                multas.size(), multaService.obtenerTotalMultas()));
    }
    
    private void mostrarInfo(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
} 