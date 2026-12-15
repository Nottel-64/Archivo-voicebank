import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/view/main-view.fxml"));
        Scene scene = new Scene(loader.load());
        // Hoja de estilos: fondo celeste y botones turquesa
        scene.getStylesheets().add(App.class.getResource("/view/estilos.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("Registros de VoiceBank");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
