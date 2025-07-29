package com.mycompany.controllers;

import com.mycompany.models.Usuario;
import com.mycompany.models.PagoMensual;
import com.mycompany.services.UsuarioService;
import com.mycompany.services.PagoService;
import com.mycompany.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.KeyCode;
import javafx.application.Platform;
import java.util.Optional;
import javafx.scene.control.ButtonBar;

public class UsuarioTableController {
    
    // Clase interna para identificar la celda en edición
    private static class EditingCell {
        final int usuarioId;
        final int periodoId;
        final int rowIndex;
        final int columnIndex;
        
        EditingCell(int usuarioId, int periodoId, int rowIndex, int columnIndex) {
            this.usuarioId = usuarioId;
            this.periodoId = periodoId;
            this.rowIndex = rowIndex;
            this.columnIndex = columnIndex;
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            EditingCell that = (EditingCell) o;
            return usuarioId == that.usuarioId && 
                   periodoId == that.periodoId &&
                   rowIndex == that.rowIndex &&
                   columnIndex == that.columnIndex;
        }
    }
    
    public TableView<Usuario> usuariosTable;
    public TableColumn<Usuario, String> identificadorColumn;
    public TableColumn<Usuario, String> nombreColumn;
    public TableColumn<Usuario, String> apellidoPaternoColumn;
    public TableColumn<Usuario, String> apellidoMaternoColumn;
    public TableColumn<Usuario, String> sectorColumn;
    public TableColumn<Usuario, String> totalColumn;
    
    public TextField busquedaTextField;
    public ComboBox<String> filtroEstadoPagoComboBox;
    
    // Columnas de pagos mensuales
    public TableColumn<Usuario, String> enero2025Column;
    public TableColumn<Usuario, String> febrero2025Column;
    public TableColumn<Usuario, String> marzo2025Column;
    public TableColumn<Usuario, String> abril2025Column;
    public TableColumn<Usuario, String> mayo2025Column;
    public TableColumn<Usuario, String> junio2025Column;
    public TableColumn<Usuario, String> julio2025Column;
    public TableColumn<Usuario, String> agosto2025Column;
    public TableColumn<Usuario, String> septiembre2025Column;
    public TableColumn<Usuario, String> octubre2025Column;
    public TableColumn<Usuario, String> noviembre2025Column;
    public TableColumn<Usuario, String> diciembre2025Column;
    
    private ObservableList<Usuario> usuarios = FXCollections.observableArrayList();
    private FilteredList<Usuario> usuariosFiltrados;
    private SortedList<Usuario> usuariosOrdenados;
    
    private static final int PAGO_DEFAULT = 60;
    
    // Cambiar el tipo de currentEditingCell
    private EditingCell currentEditingCell = null;
    
    private UsuarioService usuarioService;
    private PagoService pagoService;
    
    public UsuarioTableController() {
        this.usuarioService = new UsuarioService();
        this.pagoService = new PagoService();
    }
    
    public void initialize() {
        // Configurar las columnas de información de usuario
        configurarColumnasUsuario();
        
        // Configurar las columnas de pagos
        configurarColumnasPago();
        
        // Configurar filtros
        configurarFiltros();
        
        // Configurar atajos de teclado
        configurarAtajosTeclado();
        
        // Cargar datos
        cargarUsuarios();
        cargarPagos();
    }

    private void configurarAtajosTeclado() {
        usuariosTable.setOnKeyPressed(event -> {
            if (event.isControlDown() && event.getCode() == KeyCode.T) {
                Usuario usuarioSeleccionado = usuariosTable.getSelectionModel().getSelectedItem();
                if (usuarioSeleccionado != null) {
                    marcarTodosPagos(usuarioSeleccionado);
                }
                event.consume(); // Evitar que el evento se propague
            }
        });
        
        // Asegurar que la tabla pueda recibir foco para los atajos de teclado
        usuariosTable.setFocusTraversable(true);
    }

    private void marcarTodosPagos(Usuario usuario) {
        Optional<ButtonType> result = AlertUtils.mostrarConfirmacion(
            "Confirmar pago completo",
            "¿Está seguro que desea marcar todos los meses como pagados para " + 
            usuario.getNombre() + " " + usuario.getApellidoPaterno() + "?"
        );
        
        if (result.isPresent() && result.get().getButtonData() == ButtonBar.ButtonData.OK_DONE) {
            // Marcar todos los períodos del 1 al 12 como pagados
            for (int periodo = 1; periodo <= 12; periodo++) {
                establecerPago(usuario, periodo, PAGO_DEFAULT);
            }
            
            System.out.println("Todos los pagos marcados para usuario: " + usuario.getNombre());
        }
    }
    
    private void configurarColumnasUsuario() {
        identificadorColumn.setCellValueFactory(new PropertyValueFactory<>("identificador"));
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        apellidoPaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoPaterno"));
        apellidoMaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoMaterno"));
        sectorColumn.setCellValueFactory(new PropertyValueFactory<>("sector"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("total"));
        
        // Hacer las columnas editables
        usuariosTable.setEditable(true);
    }
    
    private void configurarColumnasPago() {
        configurarColumnaPago(enero2025Column, 1);
        configurarColumnaPago(febrero2025Column, 2);
        configurarColumnaPago(marzo2025Column, 3);
        configurarColumnaPago(abril2025Column, 4);
        configurarColumnaPago(mayo2025Column, 5);
        configurarColumnaPago(junio2025Column, 6);
        configurarColumnaPago(julio2025Column, 7);
        configurarColumnaPago(agosto2025Column, 8);
        configurarColumnaPago(septiembre2025Column, 9);
        configurarColumnaPago(octubre2025Column, 10);
        configurarColumnaPago(noviembre2025Column, 11);
        configurarColumnaPago(diciembre2025Column, 12);
    }
    
    private void configurarColumnaPago(TableColumn<Usuario, String> columna, int periodoId) {
        // Configurar el valor de la celda
        columna.setCellValueFactory(cellData -> 
            cellData.getValue().getPago(periodoId).estadoProperty()
        );
        
        // Configurar la celda para mostrar checkbox o valor
        columna.setCellFactory(tc -> new TableCell<Usuario, String>() {
            private boolean isEditing = false;
            private final TextField textField = new TextField();
            
            private EditingCell getCurrentEditingCellInfo() {
                if (getTableRow() != null && getTableRow().getItem() != null) {
                    return new EditingCell(
                        getTableRow().getItem().getUsuarioId(),
                        periodoId,
                        getTableRow().getIndex(),
                        getTableView().getColumns().indexOf(getTableColumn())
                    );
                }
                return null;
            }
            
            private void iniciarEdicionEnCelda(EditingCell cellInfo, String valorInicial) {
                System.out.println("=== INICIANDO EDICIÓN DE CELDA ===");
                System.out.println("Información de la celda objetivo:");
                System.out.println("- ID Usuario: " + cellInfo.usuarioId);
                System.out.println("- Periodo: " + cellInfo.periodoId);
                System.out.println("- Fila: " + cellInfo.rowIndex);
                System.out.println("- Columna: " + cellInfo.columnIndex);
                System.out.println("- Valor inicial: " + (valorInicial.isEmpty() ? "vacío" : "$" + valorInicial));
                
                // Seleccionar la celda específica
                System.out.println(">>> Seleccionando celda en tabla");
                getTableView().getSelectionModel().select(cellInfo.rowIndex, getTableColumn());
                
                // Configurar estado de edición
                System.out.println(">>> Configurando estado de edición");
                currentEditingCell = cellInfo;
                isEditing = true;
                
                // Configurar TextField
                System.out.println(">>> Preparando TextField para edición");
                setText(null);
                textField.setText(valorInicial);
                setGraphic(textField);
                
                // Iniciar edición
                System.out.println(">>> Iniciando proceso de edición");
                Platform.runLater(() -> {
                    startEdit();
                    textField.requestFocus();
                    textField.selectAll();
                    System.out.println(">>> Edición iniciada exitosamente");
                    System.out.println("- TextField visible y enfocado");
                    System.out.println("- Texto seleccionado: " + valorInicial);
                });
                System.out.println("=== FIN INICIALIZACIÓN DE EDICIÓN ===\n");
            }
            
            private boolean isThisCellEditing() {
                EditingCell thisCell = getCurrentEditingCellInfo();
                return thisCell != null && thisCell.equals(currentEditingCell);
            }
            
            {
                // Configurar el textfield para edición
                textField.setOnAction(e -> {
                    System.out.println("*** ACCIÓN DEL TEXTFIELD (ENTER) ***");
                    commitEdit();
                });
                
                // Agregar manejo de la tecla Escape
                textField.setOnKeyPressed(e -> {
                    if (e.getCode() == javafx.scene.input.KeyCode.ESCAPE) {
                        System.out.println("*** TECLA ESCAPE PRESIONADA ***");
                        isEditing = false;
                        currentEditingCell = null;
                        cancelEdit();
                    }
                });
                
                textField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
                    if (!isNowFocused) {
                        System.out.println("*** TEXTFIELD PERDIÓ EL FOCO ***");
                        commitEdit();
                    }
                });
                
                // Manejar clics
                setOnMouseClicked(e -> {
                    System.out.println("=== CLIC DETECTADO ===");
                    
                    if (e.getButton() == MouseButton.SECONDARY) {
                        System.out.println("=== CLIC DERECHO DETECTADO ===");
                        
                        if (getTableRow() != null && getTableRow().getItem() != null) {
                            Usuario usuario = getTableRow().getItem();
                            int montoActual = usuario.getPago(periodoId).getMonto();
                            
                            // Información detallada de la celda
                            System.out.println("=== INFORMACIÓN DE LA CELDA ===");
                            System.out.println("Usuario: " + usuario.getNombre() + " " + usuario.getApellidoPaterno());
                            System.out.println("ID Usuario: " + usuario.getUsuarioId());
                            System.out.println("Fila: " + getTableRow().getIndex());
                            System.out.println("Columna: " + getTableColumn().getText() + " (Periodo " + periodoId + ")");
                            System.out.println("Monto actual: $" + montoActual);
                            System.out.println("Posición en tabla: [" + getTableRow().getIndex() + ", " + 
                                getTableView().getColumns().indexOf(getTableColumn()) + "]");
                            System.out.println("=== FIN INFORMACIÓN DE LA CELDA ===");
                            
                            // Guardar la información de la celda antes de mostrar el diálogo
                            EditingCell cellInfo = getCurrentEditingCellInfo();
                            
                            if (montoActual > 0) {
                                System.out.println(">>> Iniciando proceso de edición para celda con monto existente");
                                System.out.println("Mostrando confirmación para editar pago existente");
                                Optional<ButtonType> result = AlertUtils.mostrarConfirmacion(
                                    "Confirmar edición",
                                    "¿Está seguro que desea modificar este pago?"
                                );
                                if (result.isPresent() && result.get().getButtonData() == ButtonBar.ButtonData.OK_DONE) {
                                    System.out.println(">>> Usuario confirmó - Preparando edición");
                                    System.out.println("Estado actual de la celda:");
                                    System.out.println("- Valor a editar: $" + montoActual);
                                    System.out.println("- Periodo: " + periodoId + " (" + getTableColumn().getText() + ")");
                                    System.out.println("- Posición exacta: Fila " + cellInfo.rowIndex + ", Columna " + cellInfo.columnIndex);
                                    
                                    if (cellInfo != null) {
                                        System.out.println(">>> Iniciando edición en celda específica");
                                        iniciarEdicionEnCelda(cellInfo, String.valueOf(montoActual));
                                    }
                                } else {
                                    System.out.println("Usuario canceló la edición - No se realizarán cambios");
                                }
                            } else {
                                System.out.println(">>> Iniciando edición directa en celda vacía");
                                System.out.println("- Periodo: " + periodoId + " (" + getTableColumn().getText() + ")");
                                System.out.println("- Posición exacta: Fila " + cellInfo.rowIndex + ", Columna " + cellInfo.columnIndex);
                                
                                if (cellInfo != null) {
                                    iniciarEdicionEnCelda(cellInfo, "");
                                }
                            }
                        } else {
                            System.out.println("ERROR: No se pudo obtener información de la celda (fila o item nulo)");
                        }
                        System.out.println("=== FIN CLIC DERECHO ===\n");
                    } else {
                        // Solo procesar clic izquierdo simple si no estamos editando
                        if (!isEditing) {
                            System.out.println(">>> PROCESANDO CLIC IZQUIERDO SIMPLE (toggle $60)");
                            
                            // Si hay una celda en edición, ignorar el clic
                            if (currentEditingCell != null) {
                                System.out.println("CANCELADO: Hay otra celda en edición");
                                return;
                            }
                            
                            // Verificar que tengamos una fila válida
                            if (getTableRow() == null || getTableRow().getItem() == null) {
                                System.out.println("CANCELADO: Fila o item nulo");
                                return;
                            }
                            
                            // Clic izquierdo para alternar entre $0 y $60
                            Usuario usuario = getTableRow().getItem();
                            int montoActual = usuario.getPago(periodoId).getMonto();
                            System.out.println("Monto actual: " + montoActual);
                            
                            if (montoActual > 0) {
                                System.out.println("Mostrando confirmación para eliminar pago");
                                Optional<ButtonType> result = AlertUtils.mostrarConfirmacion(
                                    "Confirmar cambio",
                                    "¿Está seguro que desea eliminar el pago?"
                                );
                                if (result.isPresent() && result.get().getButtonData() == ButtonBar.ButtonData.OK_DONE) {
                                    System.out.println("Confirmado - estableciendo pago en 0");
                                    establecerPago(usuario, periodoId, 0);
                                } else {
                                    System.out.println("Cancelado por el usuario");
                                }
                            } else {
                                System.out.println("Estableciendo pago en $60 directamente");
                                establecerPago(usuario, periodoId, PAGO_DEFAULT);
                            }
                            System.out.println("=== FIN CLIC IZQUIERDO ===\n");
                        }
                    }
                });
                
                // Estilo para que la celda parezca clickeable
                setStyle("-fx-alignment: CENTER; -fx-cursor: hand;");
            }
            
            @Override
            public void startEdit() {
                System.out.println("*** MÉTODO startEdit() SOBRESCRITO LLAMADO ***");
                
                if (!isEditing) {
                    System.out.println("BLOQUEANDO: No estamos en modo de edición");
                    return;
                }
                
                System.out.println("Llamando a super.startEdit()");
                super.startEdit();
                
                System.out.println("*** FIN startEdit() SOBRESCRITO ***\n");
            }
            
            @Override
            public void cancelEdit() {
                System.out.println("*** MÉTODO cancelEdit() LLAMADO ***");
                super.cancelEdit();
                setText(getItem());
                setGraphic(null);
                System.out.println("*** FIN cancelEdit() ***\n");
            }
            
            private void commitEdit() {
                System.out.println("*** COMMIT EDIT PERSONALIZADO ***");
                if (isEditing && getTableRow() != null) {
                    Usuario usuario = getTableRow().getItem();
                    if (usuario != null) {
                        String text = textField.getText();
                        System.out.println("Texto ingresado: '" + text + "'");
                        if (text != null && !text.trim().isEmpty()) {
                            try {
                                int monto = Integer.parseInt(text.trim());
                                System.out.println("Estableciendo pago: " + monto);
                                establecerPago(usuario, periodoId, monto);
                            } catch (NumberFormatException ex) {
                                System.out.println("Error de formato numérico");
                            }
                        } else {
                            System.out.println("Texto vacío - estableciendo en 0");
                            establecerPago(usuario, periodoId, 0);
                        }
                    }
                }
                // Siempre cerrar el modo de edición
                System.out.println("Cerrando modo de edición");
                isEditing = false;
                currentEditingCell = null;
                super.cancelEdit();
                System.out.println("*** FIN COMMIT EDIT PERSONALIZADO ***\n");
            }
            
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }
                
                if (isEditing && isThisCellEditing()) {
                    setText(null);
                    setGraphic(textField);
                    return;
                }
                
                TableRow<Usuario> row = getTableRow();
                if (row == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }
                
                Usuario usuario = row.getItem();
                if (usuario == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }
                
                PagoMensual pago = usuario.getPago(periodoId);
                int monto = pago.getMonto();
                
                setGraphic(null);
                if (monto == 0) {
                    setText(null);
                    setStyle("-fx-alignment: CENTER; -fx-cursor: hand;");
                } else if (monto == PAGO_DEFAULT) {
                    setText("60");
                    setStyle("-fx-alignment: CENTER; -fx-cursor: hand;");
                } else {
                    setText(String.format("%d", monto));
                    setStyle("-fx-alignment: CENTER; -fx-cursor: hand;");
                }
            }
        });
    }
    
    private void establecerPago(Usuario usuario, int periodoId, int monto) {
        pagoService.guardarPago(usuario.getUsuarioId(), periodoId, monto);
        if (monto > 0) {
            usuario.setPago(periodoId, monto);
        } else {
            // Para eliminar el pago, establecer en 0 en lugar de null
            usuario.setPago(periodoId, 0);
        }
    }
    
    private void configurarFiltros() {
        // Configurar opciones de filtro por estado de pago
        filtroEstadoPagoComboBox.setItems(FXCollections.observableArrayList(
            "Todos", "Con pagos", "Sin pagos"
        ));
        filtroEstadoPagoComboBox.setValue("Todos");
        
        // Crear lista filtrada
        usuariosFiltrados = new FilteredList<>(usuarios, p -> true);
        
        // Configurar el filtro basado en el texto de búsqueda
        busquedaTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            aplicarFiltros();
        });
        
        // Configurar el listener para el ComboBox de estado de pago
        filtroEstadoPagoComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            aplicarFiltros();
        });
        
        // Crear lista ordenada y vincularla a la tabla
        usuariosOrdenados = new SortedList<>(usuariosFiltrados);
        usuariosOrdenados.comparatorProperty().bind(usuariosTable.comparatorProperty());
        usuariosTable.setItems(usuariosOrdenados);
    }
    
    private void aplicarFiltros() {
        usuariosFiltrados.setPredicate(usuario -> {
            String textoBusqueda = busquedaTextField.getText().toLowerCase();
            String estadoPago = filtroEstadoPagoComboBox.getValue();
            
            // Si el texto de búsqueda está vacío y no hay filtros especiales, mostrar todo
            if (textoBusqueda.isEmpty() && estadoPago.equals("Todos")) {
                return true;
            }
            
            // Filtrar por estado de pago
            if (!estadoPago.equals("Todos")) {
                boolean tienePagos = usuario.getPagosPorPeriodo().values().stream()
                    .anyMatch(pago -> pago.getMonto() > 0);
                
                if (estadoPago.equals("Con pagos") && !tienePagos) return false;
                if (estadoPago.equals("Sin pagos") && tienePagos) return false;
            }
            
            // Si no hay texto de búsqueda, aplicar solo el filtro de estado
            if (textoBusqueda.isEmpty()) {
                return true;
            }
            
            // Buscar en todos los campos
            return (usuario.getIdentificador() != null && usuario.getIdentificador().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getNombre() != null && usuario.getNombre().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getApellidoPaterno() != null && usuario.getApellidoPaterno().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getApellidoMaterno() != null && usuario.getApellidoMaterno().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getSector() != null && usuario.getSector().toLowerCase().contains(textoBusqueda));
        });
    }
    
    public void cargarUsuarios() {
        usuarios.clear();
        usuarios.addAll(usuarioService.cargarUsuariosActivos());
    }

    public void cargarPagos() {
        pagoService.cargarPagosPorUsuario(usuarios);
    }
    
    public void refrescarDatos() {
        cargarUsuarios();
        cargarPagos();
    }
    
    // Getters para acceso desde MainViewController
    public TableView<Usuario> getUsuariosTable() {
        return usuariosTable;
    }
    
    public ObservableList<Usuario> getUsuarios() {
        return usuarios;
    }
} 