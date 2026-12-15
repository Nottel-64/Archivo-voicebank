package controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import model.Copyright;
import model.Utauloid;
import model.Vocaloid;
import model.VoiceBank;
import repository.VoiceBankRepository;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class MainController {

    // Formulario (cada nombre = su fx:id en el FXML)
    @FXML private ComboBox<String> cbTipo;
    @FXML private ComboBox<String> cbNombre;
    @FXML private TextField txtMaxOctavas;
    @FXML private TextField txtMinOctavas;
    @FXML private VBox panelVocaloid;
    @FXML private CheckBox chkTieneDemo;
    @FXML private CheckBox chkPreReserva;
    @FXML private VBox panelUtauloid;
    @FXML private TextField txtUltimaUpdate;
    @FXML private CheckBox chkCopyright;

    // Tabla y mensajes
    @FXML private TableView<VoiceBank> tablaVoiceBanks;
    @FXML private TableColumn<VoiceBank, String> colTipo;
    @FXML private TableColumn<VoiceBank, String> colNombre;
    @FXML private TableColumn<VoiceBank, Double> colMaxOctavas;
    @FXML private TableColumn<VoiceBank, Double> colMinOctavas;
    @FXML private TableColumn<VoiceBank, String> colCosto;
    @FXML private Label lblMensaje;

    private final VoiceBankRepository repository = new VoiceBankRepository();
    private final ObservableList<VoiceBank> datos = FXCollections.observableArrayList();
    private final NumberFormat pesos = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Vocaloid", "Utauloid");
        onCambiarTipo();

        cbNombre.getItems().addAll(
                "Hatsune Miku", "Kasane Teto", "Megurine Luka",
                "GUMI", "Rin Kagamine", "Len Kagamine"
        );

        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colMaxOctavas.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getMaxOctavas()));
        colMinOctavas.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getMinOctavas()));
        colCosto.setCellValueFactory(c -> new SimpleStringProperty(pesos.format(c.getValue().calcularCostofinal())));

        tablaVoiceBanks.setItems(datos);

        tablaVoiceBanks.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                cargarEnFormulario(actual);
            }
        });

        try {
            repository.cargar();
            datos.setAll(repository.listar());
        } catch (SQLException e) {
            mostrarMensaje("Error al leer la base de datos: " + e.getMessage(), true);
        }
    }

    /** Solo queda habilitado el panel del tipo elegido; el otro se deshabilita. */
    @FXML
    private void onCambiarTipo() {
        String tipo = cbTipo.getValue();
        panelVocaloid.setDisable(!"Vocaloid".equals(tipo));
        panelUtauloid.setDisable(!"Utauloid".equals(tipo));
    }

    @FXML
    private void onRegistrar() {
        try {
            VoiceBank nuevo = crearVoicebank();
            repository.agregar(nuevo);
            datos.add(nuevo);
            limpiarFormulario();
            mostrarMensaje(nuevo.getNombre() + " (" + nuevo.getTipo() + ") registrado correctamente.", false);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar en la base de datos: " + e.getMessage(), true);
        }
    }

    /** Reemplaza el banco de voz seleccionado con los datos del formulario. */
    @FXML
    private void onActualizar() {
        VoiceBank seleccionado = tablaVoiceBanks.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Debe seleccionar un VoiceBank de la tabla para actualizarlo.", true);
            return;
        }
        try {
            VoiceBank actualizado = crearVoicebank();
            repository.actualizar(seleccionado, actualizado);
            datos.set(datos.indexOf(seleccionado), actualizado);
            limpiarFormulario();
            mostrarMensaje(actualizado.getNombre() + " (" + actualizado.getTipo() + ") actualizado correctamente.", false);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (SQLException e) {
            mostrarMensaje("Error al actualizar en la base de datos: " + e.getMessage(), true);
        }
    }

    /** Deja el formulario vacío y sin fila seleccionada (para registrar uno nuevo). */
    @FXML
    private void onLimpiar() {
        limpiarFormulario();
        lblMensaje.setText("");
    }

    @FXML
    private void onEliminar() {
        VoiceBank seleccionado = tablaVoiceBanks.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Debe seleccionar un VoiceBank de la tabla para eliminarlo.", true);
            return;
        }
        try {
            repository.eliminar(seleccionado);
            datos.remove(seleccionado);
            limpiarFormulario();
            mostrarMensaje(seleccionado.getNombre() + " (" + seleccionado.getTipo() + ") eliminado correctamente.", false);
        } catch (SQLException e) {
            mostrarMensaje("Error al eliminar en la base de datos: " + e.getMessage(), true);
        }
    }

    private VoiceBank crearVoicebank() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo: debe seleccionar Vocaloid o Utauloid.");
        }

        String nombre = cbNombre.getEditor().getText().trim();
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("Nombre: no puede estar vacío.");
        }

        double maxOctavas = decimal(txtMaxOctavas, "Octava máxima: debe ser un número decimal válido.");
        double minOctavas = decimal(txtMinOctavas, "Octava mínima: debe ser un número decimal válido.");

        if ("Vocaloid".equals(tipo)) {
            Vocaloid vocaloid = new Vocaloid(nombre, maxOctavas, minOctavas);
            vocaloid.setTieneDemo(chkTieneDemo.isSelected());
            vocaloid.setSePuedePreReservar(chkPreReserva.isSelected());
            return vocaloid;
        }

        String mensajeMeses = "Última actualización: debe ser un número entero de meses mayor o igual a cero.";
        int ultimaUpdate = entero(txtUltimaUpdate, mensajeMeses);
        if (ultimaUpdate < 0) {
            throw new IllegalArgumentException(mensajeMeses);
        }

        Utauloid utauloid = new Utauloid(nombre, maxOctavas, minOctavas, ultimaUpdate);
        utauloid.copyRight(chkCopyright.isSelected());
        return utauloid;
    }

    /**
     * Copia los datos del banco de voz al formulario. El tipo queda bloqueado
     * al editar una fila existente para evitar cambios de tabla en el repositorio.
     */
    private void cargarEnFormulario(VoiceBank vb) {
        cbTipo.setValue(vb.getTipo());
        cbTipo.setDisable(true);
        cbNombre.setValue(vb.getNombre());
        cbNombre.getEditor().setText(vb.getNombre());
        txtMaxOctavas.setText(String.valueOf(vb.getMaxOctavas()));
        txtMinOctavas.setText(String.valueOf(vb.getMinOctavas()));

        chkTieneDemo.setSelected(false);
        chkPreReserva.setSelected(false);
        txtUltimaUpdate.clear();
        chkCopyright.setSelected(false);

        if (vb instanceof Vocaloid vocaloid) {
            chkTieneDemo.setSelected(vocaloid.isTieneDemo());
            chkPreReserva.setSelected(vocaloid.isSePuedePreReservar());
        } else if (vb instanceof Utauloid utauloid) {
            txtUltimaUpdate.setText(String.valueOf(utauloid.getUltimaUpdate()));
            if (utauloid instanceof Copyright copyright) {
                chkCopyright.setSelected(copyright.tieneCopyright());
            }
        }
        onCambiarTipo();
    }

    private int entero(TextField campo, String mensajeError) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private double decimal(TextField campo, String mensajeError) {
        try {
            return Double.parseDouble(campo.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private void limpiarFormulario() {
        tablaVoiceBanks.getSelectionModel().clearSelection();
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        cbNombre.setValue(null);
        cbNombre.getEditor().clear();
        txtMaxOctavas.clear();
        txtMinOctavas.clear();
        chkTieneDemo.setSelected(false);
        chkPreReserva.setSelected(false);
        txtUltimaUpdate.clear();
        chkCopyright.setSelected(false);
        onCambiarTipo();
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.getStyleClass().removeAll("mensaje-ok", "mensaje-error");
        lblMensaje.getStyleClass().add(esError ? "mensaje-error" : "mensaje-ok");
    }
}
