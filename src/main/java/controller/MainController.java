package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import model.VoiceBank;

public class MainController {

    // Formulario (cada nombre = su fx:id en el FXML)
    @FXML
    private ComboBox<String> cbTipo;
    @FXML private ComboBox<String> cbTitulo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtCopias;
    @FXML private VBox panelLibro;
    @FXML private TextField txtAutor;
    @FXML private CheckBox chkBuenEstado;
    @FXML private CheckBox chkReservado;
    @FXML private VBox panelAudioLibro;
    @FXML private TextField txtDuracion;
    @FXML private CheckBox chkCopyright;

    // Tabla y mensajes
    @FXML private TableView<VoiceBank> tablaMateriales;
    @FXML private TableColumn<VoiceBank, String> colTipo;
    @FXML private TableColumn<VoiceBank, String> colTitulo;
    @FXML private TableColumn<VoiceBank, Integer> colAnio;
    @FXML private TableColumn<VoiceBank, Integer> colCopias;
    @FXML private TableColumn<VoiceBank, String> colCosto;
    @FXML private Label lblMensaje;


}
