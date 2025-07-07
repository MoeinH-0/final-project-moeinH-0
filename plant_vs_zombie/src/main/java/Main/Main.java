package Main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {

    private static Stage mainStage;

    @Override
    public void start(Stage stage) throws IOException {

        mainStage = stage;

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/fxml/Menu/FirstPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        mainStage.setFullScreen(true);
        mainStage.setFullScreenExitHint("");
        setIcon();
        mainStage.setTitle("Plants vs Zombies");
        mainStage.setScene(scene);
        mainStage.show();


    }

    public static void main(String[] args) {
        launch();
    }

    public static void setScene(Scene scene) {
        mainStage.setScene(scene);
    }

    private void setIcon() {

        mainStage.getIcons().add(new Image(Objects.requireNonNull
                (getClass().getResource
                        ("/menu/icon.png")).toExternalForm()));

    }
}