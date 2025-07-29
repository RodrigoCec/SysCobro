package com.mycompany.controlls;

import com.mycompany.models.Usuario;
import com.mycompany.database.DatabaseConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.beans.property.SimpleBooleanProperty;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class UsuariosViewController implements Initializable {
    @FXML private TableView<Usuario> usuariosTable;
    @FXML private TableColumn<Usuario, String> identificadorColumn;
    @FXML private TableColumn<Usuario, String> nombreColumn;
    @FXML private TableColumn<Usuario, String> apellidoPaternoColumn;
    @FXML private TableColumn<Usuario, String> apellidoMaternoColumn;
    @FXML private TableColumn<Usuario, String> sectorColumn;
    @FXML private TableColumn<Usuario, String> estadoColumn;
    @FXML private TableColumn<Usuario, Void> accionesColumn;
    
    // Controles de filtrado
    @FXML private TextField busquedaTextField;
    @FXML private ComboBox<String> filtroEstadoComboBox;

    private ObservableList<Usuario> usuarios = FXCollections.observableArrayList();
    private FilteredList<Usuario> usuariosFiltrados;
    private SortedList<Usuario> usuariosOrdenados;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurarColumnas();
        configurarFiltros();
        cargarUsuarios();
    }

    private void configurarColumnas() {
        // Hacer la tabla editable
        usuariosTable.setEditable(true);

        // Configurar colores de fila según el estado del usuario
        usuariosTable.setRowFactory(tv -> {
            TableRow<Usuario> row = new TableRow<>();
            row.itemProperty().addListener((obs, previousUser, currentUser) -> {
                if (currentUser == null) {
                    row.setStyle("");
                } else if (currentUser.getEstado()) {
                    // Usuario activo - fondo verde claro
                    row.setStyle("-fx-background-color: #e8f5e8; -fx-text-fill: black;");
                } else {
                    // Usuario inactivo - fondo rojo claro
                    row.setStyle("-fx-background-color: #fde8e8; -fx-text-fill: black;");
                }
            });
            return row;
        });

        // Configurar columnas editables
        identificadorColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        nombreColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        apellidoPaternoColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        apellidoMaternoColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        sectorColumn.setCellFactory(TextFieldTableCell.forTableColumn());

        // Configurar los valores de las columnas
        identificadorColumn.setCellValueFactory(new PropertyValueFactory<>("identificador"));
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        apellidoPaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoPaterno"));
        apellidoMaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoMaterno"));
        sectorColumn.setCellValueFactory(new PropertyValueFactory<>("sector"));
        estadoColumn.setCellValueFactory(cellData -> new SimpleBooleanProperty(cellData.getValue().getEstado()).asString());

        // Configurar la columna de estado con un ComboBox
        estadoColumn.setCellFactory(column -> new TableCell<Usuario, String>() {
            private final ComboBox<String> comboBox = new ComboBox<>(
                FXCollections.observableArrayList("Activo", "Inactivo")
            );

            {
                comboBox.setOnAction(event -> {
                    Usuario usuario = getTableRow() != null ? getTableRow().getItem() : null;
                    if (usuario != null) {
                        boolean nuevoEstado = comboBox.getValue().equals("Activo");
                        if (nuevoEstado != usuario.getEstado()) {
                            usuario.setEstado(nuevoEstado);
                            actualizarEstadoUsuario(usuario);
                        }
                    }
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }

                Usuario usuario = getTableRow() != null ? getTableRow().getItem() : null;
                if (usuario == null) {
                    setGraphic(null);
                    return;
                }

                comboBox.setValue(usuario.getEstadoTexto());
                setGraphic(comboBox);
            }
        });

        // Configurar eventos de edición
        identificadorColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setIdentificador(event.getNewValue());
            actualizarUsuario(usuario);
        });

        nombreColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setNombre(event.getNewValue());
            actualizarUsuario(usuario);
        });

        apellidoPaternoColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setApellidoPaterno(event.getNewValue());
            actualizarUsuario(usuario);
        });

        apellidoMaternoColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setApellidoMaterno(event.getNewValue());
            actualizarUsuario(usuario);
        });

        sectorColumn.setOnEditCommit(event -> {
            Usuario usuario = event.getRowValue();
            usuario.setSector(event.getNewValue());
            actualizarUsuario(usuario);
        });

        // Configurar columna de acciones con botón eliminar
        accionesColumn.setCellFactory(param -> new TableCell<>() {
            private final Button btnEliminar = new Button("Eliminar");
            {
                btnEliminar.setOnAction(event -> {
                    Usuario usuario = getTableView().getItems().get(getIndex());
                    Optional<ButtonType> result = mostrarConfirmacion(
                        "Confirmar eliminación",
                        "¿Está seguro que desea eliminar este usuario?"
                    );
                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        eliminarUsuario(usuario);
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox container = new HBox(btnEliminar);
                    container.setAlignment(Pos.CENTER);
                    setGraphic(container);
                }
            }
        });
    }

    private void configurarFiltros() {
        // Configurar opciones de filtro por estado
        filtroEstadoComboBox.setItems(FXCollections.observableArrayList(
            "Todos", "Activos", "Inactivos"
        ));
        filtroEstadoComboBox.setValue("Todos");
        
        // Crear lista filtrada
        usuariosFiltrados = new FilteredList<>(usuarios, p -> true);
        
        // Configurar el filtro basado en el texto de búsqueda
        busquedaTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            aplicarFiltros();
        });
        
        // Configurar el listener para el ComboBox de estado
        filtroEstadoComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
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
            String estadoFiltro = filtroEstadoComboBox.getValue();
            
            // Filtrar por estado
            if (!estadoFiltro.equals("Todos")) {
                boolean esActivo = usuario.getEstado();
                if (estadoFiltro.equals("Activos") && !esActivo) return false;
                if (estadoFiltro.equals("Inactivos") && esActivo) return false;
            }
            
            // Si no hay texto de búsqueda, aplicar solo el filtro de estado
            if (textoBusqueda.isEmpty()) {
                return true;
            }
            
            // Buscar en todos los campos con verificación de null
            return (usuario.getIdentificador() != null && usuario.getIdentificador().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getNombre() != null && usuario.getNombre().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getApellidoPaterno() != null && usuario.getApellidoPaterno().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getApellidoMaterno() != null && usuario.getApellidoMaterno().toLowerCase().contains(textoBusqueda)) ||
                   (usuario.getSector() != null && usuario.getSector().toLowerCase().contains(textoBusqueda));
        });
    }

    private void actualizarEstadoUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET estado = ? WHERE usuario_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuario.getEstado() ? 1 : 0);
            stmt.setInt(2, usuario.getUsuarioId());
            stmt.executeUpdate();
            
            // Actualizar la vista principal para reflejar los cambios
            // Nota: La lógica de cargar usuarios ahora está en UsuarioTableController
            // No es necesario actualizar la vista principal desde aquí
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarError("Error", "No se pudo actualizar el estado del usuario.");
            cargarUsuarios(); // Recargar datos en caso de error
        }
    }

    private void actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET identificador = ?, nombre = ?, apellidoPaterno = ?, " +
                    "apellidoMaterno = ?, sector = ? WHERE usuario_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getIdentificador());
            stmt.setString(2, usuario.getNombre());
            stmt.setString(3, usuario.getApellidoPaterno());
            stmt.setString(4, usuario.getApellidoMaterno());
            stmt.setString(5, usuario.getSector());
            stmt.setInt(6, usuario.getUsuarioId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarError("Error", "No se pudo actualizar el usuario.");
            cargarUsuarios(); // Recargar datos en caso de error
        }
    }

    public void cargarUsuarios() {
        usuarios.clear();
        String sql = "SELECT usuario_id, identificador, nombre, apellidoPaterno, apellidoMaterno, sector, estado FROM usuarios";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                usuarios.add(new Usuario(
                    rs.getInt("usuario_id"),
                    rs.getString("identificador"),
                    rs.getString("nombre"),
                    rs.getString("apellidoPaterno"),
                    rs.getString("apellidoMaterno"),
                    rs.getString("sector"),
                    rs.getInt("estado") == 1
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarError("Error al cargar usuarios", "No se pudieron cargar los usuarios de la base de datos.");
        }
    }

    @FXML
    private void onAgregarUsuario(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/usuarioFormView.fxml"));
            Parent root = loader.load();
            
            UsuarioFormController controller = loader.getController();
            controller.setUsuariosViewController(this);
            
            Stage stage = new Stage();
            stage.setTitle("Agregar Usuario");
            stage.setScene(new Scene(root));
            stage.showAndWait();
            
        } catch (IOException e) {
            e.printStackTrace();
            mostrarError("Error", "No se pudo abrir el formulario de usuario.");
        }
    }

    private void eliminarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET estado = 0 WHERE usuario_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, usuario.getUsuarioId());
            stmt.executeUpdate();
            cargarUsuarios();
            
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarError("Error", "No se pudo dar de baja al usuario.");
        }
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private Optional<ButtonType> mostrarConfirmacion(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        return alert.showAndWait();
    }
} 