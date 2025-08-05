package View.Menu;

import Main.Main;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.image.ImageView;

import java.io.IOException;

public class Welcome {

    @FXML
    private ImageView loginImage;

    @FXML
    private ImageView signupImage;

    @FXML
    void initialize() {
        loginImage.setOpacity(0.0);
        signupImage.setOpacity(0.0);
        loginImage.setOnMouseClicked(event -> {
            new Thread(() -> {
                FXMLLoader fxmlLoader =
                        new FXMLLoader(getClass().getResource("/fxml/Menu/Login.fxml"));
                Parent root = null;
                try {
                    root = fxmlLoader.load();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                Parent finalRoot = root;
                Platform.runLater(() -> Main.setRoot(finalRoot));
            }).start();
            loginImage.setCursor(Cursor.DEFAULT);
            loginImage.setOpacity(0.0);
        });
        loginImage.setOnMouseEntered(event -> {
            loginImage.setCursor(Cursor.HAND);
            loginImage.setOpacity(1.0);
        });
        loginImage.setOnMouseExited(event -> {
            loginImage.setCursor(Cursor.DEFAULT);
            loginImage.setOpacity(0.0);
        });
        signupImage.setOnMouseClicked(event -> {
            new Thread(() -> {
                FXMLLoader fxmlLoader =
                        new FXMLLoader(getClass().getResource("/fxml/Menu/Signup.fxml"));
                Parent root = null;
                try {
                    root = fxmlLoader.load();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                Parent finalRoot = root;
                Platform.runLater(() -> Main.setRoot(finalRoot));
            }).start();
            signupImage.setCursor(Cursor.DEFAULT);
            signupImage.setOpacity(0.0);
        });
        signupImage.setOnMouseEntered(event -> {
            signupImage.setCursor(Cursor.HAND);
            signupImage.setOpacity(1.0);
        });
        signupImage.setOnMouseExited(event -> {
            signupImage.setCursor(Cursor.DEFAULT);
            signupImage.setOpacity(0.0);
        });
    }
}
