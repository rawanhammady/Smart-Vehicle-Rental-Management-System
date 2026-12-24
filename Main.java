import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // load windows made in scene builder
        FXMLLoader loader = new FXMLLoader(new java.io.File("main_view.fxml").toURI().toURL());        
        Scene scene = new Scene(loader.load());
        stage.setTitle("Smart Vehicle Rental System");
        stage.setScene(scene);
        stage.show(); // displays window
    }

    public static void main(String[] args) {
        launch(args); // start JavaFX
    }
}