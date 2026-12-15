package controller;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import model.Utauloid;
import model.Vocaloid;
import model.VoiceBank;
import repository.VoiceBankRepository;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class MainController {

    private static final String TIPO_VOCALOID = "Vocaloid";
    private static final String TIPO_UTAULOID = "Utauloid";

    private final VoiceBankRepository repositorio = new VoiceBankRepository();
    private final NumberFormat formatoPesos = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"));

    // Formulario (cada nombre = su fx:id en el FXML)
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtMaxOctavas;
    @FXML private TextField txtMinOctavas;

    @FXML private HBox panelVocaloid;
    @FXML private CheckBox chkDemo;
    @FXML private CheckBox chkPreReserva;

    @FXML private HBox panelUtauloid;
    @FXML private TextField txtUltimaUpdate;
    @FXML private CheckBox chkCopyright;

    // Tabla y mensajes
    @FXML private TableView<VoiceBank> tablaBancos;
    @FXML private TableColumn<VoiceBank, Number> colId;
    @FXML private TableColumn<VoiceBank, String> colTipo;
    @FXML private TableColumn<VoiceBank, String> colNombre;
    @FXML private TableColumn<VoiceBank, Number> colMax;
    @FXML private TableColumn<VoiceBank, Number> colMin;
    @FXML private TableColumn<VoiceBank, String> colCosto;
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(TIPO_VOCALOID, TIPO_UTAULOID));
        cbTipo.valueProperty().addListener((obs, anterior, nuevo) -> mostrarPanelSegunTipo());
        cbTipo.getSelectionModel().selectFirst();
        mostrarPanelSegunTipo();

        colId.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getId()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipo()));
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colMax.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getMaxOctavas()));
        colMin.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getMinOctavas()));
        colCosto.setCellValueFactory(d ->
                new SimpleStringProperty(formatoPesos.format(d.getValue().calcularCostofinal())));

        cargarTabla();
    }

    @FXML
    private void onAgregar() {
        try {
            String nombre = txtNombre.getText();
            double max = leerDecimal(txtMaxOctavas.getText(), "octava máxima");
            double min = leerDecimal(txtMinOctavas.getText(), "octava mínima");

            VoiceBank banco;
            if (TIPO_VOCALOID.equals(cbTipo.getValue())) {
                banco = new Vocaloid(nombre, max, min, chkDemo.isSelected(), chkPreReserva.isSelected());
            } else {
                int ultimaUpdate = leerEntero(txtUltimaUpdate.getText(), "última actualización");
                Utauloid u = new Utauloid(nombre, max, min, ultimaUpdate);
                u.copyRight(chkCopyright.isSelected());
                banco = u;
            }

            repositorio.guardar(banco);
            mostrarMensaje("Registro guardado (id " + banco.getId() + ").", false);
            limpiarFormulario();
            cargarTabla();

        } catch (IllegalArgumentException e) {
            // Errores de validación del modelo o de números mal escritos
            mostrarMensaje(e.getMessage(), true);
        } catch (SQLException e) {
            mostrarMensaje("Error de base de datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onEliminar() {
        VoiceBank seleccionado = tablaBancos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un registro de la tabla para eliminarlo.", true);
            return;
        }
        try {
            if (repositorio.eliminar(seleccionado)) {
                mostrarMensaje("Registro eliminado.", false);
            } else {
                mostrarMensaje("El registro ya no existía.", true);
            }
            cargarTabla();
        } catch (SQLException e) {
            mostrarMensaje("Error de base de datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onLimpiar() {
        limpiarFormulario();
        mostrarMensaje("", false);
    }

    // ---------- utilidades ----------

    private void cargarTabla() {
        try {
            tablaBancos.setItems(FXCollections.observableArrayList(repositorio.listarTodos()));
        } catch (SQLException e) {
            mostrarMensaje("No se pudo leer la base de datos: " + e.getMessage(), true);
        }
    }

    private void mostrarPanelSegunTipo() {
        boolean esVocaloid = TIPO_VOCALOID.equals(cbTipo.getValue());
        panelVocaloid.setVisible(esVocaloid);
        panelVocaloid.setManaged(esVocaloid);
        panelUtauloid.setVisible(!esVocaloid);
        panelUtauloid.setManaged(!esVocaloid);
    }

    private void limpiarFormulario() {
        txtNombre.clear();
        txtMaxOctavas.clear();
        txtMinOctavas.clear();
        txtUltimaUpdate.clear();
        chkDemo.setSelected(false);
        chkPreReserva.setSelected(false);
        chkCopyright.setSelected(false);
    }

    private double leerDecimal(String texto, String campo) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ERROR: la " + campo + " debe ser un número (ej: 2.5).");
        }
    }

    private int leerEntero(String texto, String campo) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ERROR: la " + campo + " debe ser un número entero.");
        }
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
        lblMensaje.getStyleClass().add(esError ? "mensaje-error" : "mensaje-ok");
    }
}
