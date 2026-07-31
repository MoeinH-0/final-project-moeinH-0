package View.Menu;

import Main.Main;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class MenuController {

    @FXML
    private ImageView adventureImage;

    @FXML
    private ImageView optionsImage;

    @FXML
    private ImageView quitImage;

    @FXML
    private ImageView scoreboardImage;

    @FXML
    void adventureMouseClicked(MouseEvent event) {
        new Thread(() -> {
            FXMLLoader fxmlLoader =
                    new FXMLLoader(getClass().getResource("/fxml/Chapters/DayChapter.fxml"));
            Parent root = null;
            try {
                root = fxmlLoader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }

            Parent finalRoot = root;
            Platform.runLater(() -> Main.setRoot(finalRoot));
        }).start();
        adventureImage.setOpacity(0.0);
        adventureImage.setCursor(Cursor.DEFAULT);
    }

    @FXML
    void adventureMouseEntered(MouseEvent event) {
        adventureImage.setCursor(Cursor.HAND);
        adventureImage.setOpacity(1.0);
    }

    @FXML
    void adventureMouseExited(MouseEvent event) {
        adventureImage.setCursor(Cursor.DEFAULT);
        adventureImage.setOpacity(0.0);
    }

    @FXML
    void optionsMouseClicked(MouseEvent event) {
        new Thread(() -> {
            FXMLLoader fxmlLoader =
                    new FXMLLoader(getClass().getResource("/fxml/Menu/Setting.fxml"));
            Parent root = null;
            try {
                root = fxmlLoader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }

            Parent finalRoot = root;
            Platform.runLater(() -> Main.setRoot(finalRoot));
        }).start();
        optionsImage.setOpacity(0.0);
        optionsImage.setCursor(Cursor.DEFAULT);
    }

    @FXML
    void optionsMouseEntered(MouseEvent event) {
        optionsImage.setCursor(Cursor.HAND);
        optionsImage.setOpacity(1.0);
    }

    @FXML
    void optionsMouseExited(MouseEvent event) {
        optionsImage.setCursor(Cursor.DEFAULT);
        optionsImage.setOpacity(0.0);
    }

    @FXML
    void quitMouseClicked(MouseEvent event) {
        Platform.exit();
    }

    @FXML
    void quitMouseEntered(MouseEvent event) {
        quitImage.setCursor(Cursor.HAND);
        quitImage.setOpacity(1.0);
    }

    @FXML
    void quitMouseExited(MouseEvent event) {
        quitImage.setCursor(Cursor.DEFAULT);
        quitImage.setOpacity(0.0);
    }

    @FXML
    void scoreboardMouseClicked(MouseEvent event) {
        new Thread(() -> {
            FXMLLoader fxmlLoader =
                    new FXMLLoader(getClass().getResource("/fxml/Menu/Scoreboard.fxml"));
            Parent root = null;
            try {
                root = fxmlLoader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }

            Parent finalRoot = root;
            Platform.runLater(() -> Main.setRoot(finalRoot));
        }).start();
        scoreboardImage.setOpacity(0.0);
        scoreboardImage.setCursor(Cursor.DEFAULT);
    }

    @FXML
    void scoreboardMouseEntered(MouseEvent event) {
        scoreboardImage.setCursor(Cursor.HAND);
        scoreboardImage.setOpacity(1.0);
    }

    @FXML
    void scoreboardMouseExited(MouseEvent event) {
        scoreboardImage.setCursor(Cursor.DEFAULT);
        scoreboardImage.setOpacity(0.0);
    }

}
