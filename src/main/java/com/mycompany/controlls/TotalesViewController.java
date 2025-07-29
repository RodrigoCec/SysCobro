package com.mycompany.controlls;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class TotalesViewController implements Initializable {
    @FXML private TableView<TotalesFila> totalesTable;
    @FXML private TableColumn<TotalesFila, Integer> eneroColumn;
    @FXML private TableColumn<TotalesFila, Integer> febreroColumn;
    @FXML private TableColumn<TotalesFila, Integer> marzoColumn;
    @FXML private TableColumn<TotalesFila, Integer> abrilColumn;
    @FXML private TableColumn<TotalesFila, Integer> mayoColumn;
    @FXML private TableColumn<TotalesFila, Integer> junioColumn;
    @FXML private TableColumn<TotalesFila, Integer> julioColumn;
    @FXML private TableColumn<TotalesFila, Integer> agostoColumn;
    @FXML private TableColumn<TotalesFila, Integer> septiembreColumn;
    @FXML private TableColumn<TotalesFila, Integer> octubreColumn;
    @FXML private TableColumn<TotalesFila, Integer> noviembreColumn;
    @FXML private TableColumn<TotalesFila, Integer> diciembreColumn;
    @FXML private TableColumn<TotalesFila, Integer> totalGeneralColumn;
    @FXML private ComboBox<String> mesComboBox;
    @FXML private TableView<UsuarioDeudor> usuariosDeudoresTable;
    @FXML private TableColumn<UsuarioDeudor, String> identificadorColumn;
    @FXML private TableColumn<UsuarioDeudor, String> nombreColumn;
    @FXML private TableColumn<UsuarioDeudor, String> apellidoPaternoColumn;
    @FXML private TableColumn<UsuarioDeudor, String> apellidoMaternoColumn;
    @FXML private TableColumn<UsuarioDeudor, Number> enumeradoColumn;
    private final String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

    private ObservableList<TotalesFila> datos = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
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
        totalGeneralColumn.setCellValueFactory(new PropertyValueFactory<>("totalGeneral"));
        totalesTable.setItems(datos);
        cargarTotales();
        // Inicializar ComboBox de meses
        mesComboBox.setItems(FXCollections.observableArrayList(meses));
        mesComboBox.getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && newVal.intValue() >= 0) {
                cargarUsuariosDeudores(newVal.intValue() + 1);
            } else {
                usuariosDeudoresTable.setItems(FXCollections.observableArrayList());
            }
        });
        // Configurar columnas de la tabla de deudores
        identificadorColumn.setCellValueFactory(new PropertyValueFactory<>("identificador"));
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        apellidoPaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoPaterno"));
        apellidoMaternoColumn.setCellValueFactory(new PropertyValueFactory<>("apellidoMaterno"));
        enumeradoColumn.setCellValueFactory(cellData -> javafx.beans.binding.Bindings.createIntegerBinding(() -> usuariosDeudoresTable.getItems().indexOf(cellData.getValue()) + 1));
    }

    private void cargarTotales() {
        int[] totalesMes = new int[12];
        int totalGeneral = 0;
        String sql = "SELECT periodo_id, SUM(monto) as total FROM pagos GROUP BY periodo_id ORDER BY periodo_id";
        try (Connection conn = com.mycompany.database.DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int periodo = rs.getInt("periodo_id");
                int total = rs.getInt("total");
                if (periodo >= 1 && periodo <= 12) {
                    totalesMes[periodo - 1] = total;
                    totalGeneral += total;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        datos.clear();
        datos.add(new TotalesFila(
            totalesMes[0], totalesMes[1], totalesMes[2], totalesMes[3], totalesMes[4], totalesMes[5],
            totalesMes[6], totalesMes[7], totalesMes[8], totalesMes[9], totalesMes[10], totalesMes[11], totalGeneral
        ));
    }

    private void cargarUsuariosDeudores(int periodoId) {
        ObservableList<UsuarioDeudor> deudores = FXCollections.observableArrayList();
        String sql = "SELECT u.identificador, u.nombre, u.apellidoPaterno, u.apellidoMaterno FROM usuarios u WHERE u.estado = 1 AND NOT EXISTS (SELECT 1 FROM pagos p WHERE p.usuario_id = u.usuario_id AND p.periodo_id = ? AND p.monto > 0)";
        try (Connection conn = com.mycompany.database.DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, periodoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    deudores.add(new UsuarioDeudor(
                        rs.getString("identificador"),
                        rs.getString("nombre"),
                        rs.getString("apellidoPaterno"),
                        rs.getString("apellidoMaterno")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        usuariosDeudoresTable.setItems(deudores);
    }

    public static class TotalesFila {
        private final int enero, febrero, marzo, abril, mayo, junio, julio, agosto, septiembre, octubre, noviembre, diciembre, totalGeneral;
        public TotalesFila(int enero, int febrero, int marzo, int abril, int mayo, int junio, int julio, int agosto, int septiembre, int octubre, int noviembre, int diciembre, int totalGeneral) {
            this.enero = enero;
            this.febrero = febrero;
            this.marzo = marzo;
            this.abril = abril;
            this.mayo = mayo;
            this.junio = junio;
            this.julio = julio;
            this.agosto = agosto;
            this.septiembre = septiembre;
            this.octubre = octubre;
            this.noviembre = noviembre;
            this.diciembre = diciembre;
            this.totalGeneral = totalGeneral;
        }
        public int getEnero() { return enero; }
        public int getFebrero() { return febrero; }
        public int getMarzo() { return marzo; }
        public int getAbril() { return abril; }
        public int getMayo() { return mayo; }
        public int getJunio() { return junio; }
        public int getJulio() { return julio; }
        public int getAgosto() { return agosto; }
        public int getSeptiembre() { return septiembre; }
        public int getOctubre() { return octubre; }
        public int getNoviembre() { return noviembre; }
        public int getDiciembre() { return diciembre; }
        public int getTotalGeneral() { return totalGeneral; }
    }

    public static class UsuarioDeudor {
        private final String identificador;
        private final String nombre;
        private final String apellidoPaterno;
        private final String apellidoMaterno;
        public UsuarioDeudor(String identificador, String nombre, String apellidoPaterno, String apellidoMaterno) {
            this.identificador = identificador;
            this.nombre = nombre;
            this.apellidoPaterno = apellidoPaterno;
            this.apellidoMaterno = apellidoMaterno;
        }
        public String getIdentificador() { return identificador; }
        public String getNombre() { return nombre; }
        public String getApellidoPaterno() { return apellidoPaterno; }
        public String getApellidoMaterno() { return apellidoMaterno; }
    }
} 