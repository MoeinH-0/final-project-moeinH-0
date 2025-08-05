package View.Menu;

import Controller.Account.PlayerController;
import Main.Main;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    PlayerController playerController;

    {
        try {
            playerController = PlayerController.getPlayerController();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private ImageView backImage;

    @FXML
    private TextField passwordFiled;

    @FXML
    private ImageView submitImage;

    @FXML
    private TextField usernameFiled;

    @FXML
    private ImageView warningImage;

    private void login() {
        String status;
        try {
            status = playerController.
                    login(usernameFiled.getText(), passwordFiled.getText());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if (status.equals("Success")) {
            new Thread(() -> {
                FXMLLoader fxmlLoader =
                        new FXMLLoader(getClass().getResource("/fxml/Menu/Menu.fxml"));
                Parent root = null;
                try {
                    root = fxmlLoader.load();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                Parent finalRoot = root;
                Platform.runLater(() -> Main.setRoot(finalRoot));
            }).start();

        } else
            warningImage.setVisible(true);
    }

    @FXML
    void backMouseClicked(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Menu/Welcome.fxml"));
        try {
            Main.setRoot(fxmlLoader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @FXML
    void backMouseEntered(MouseEvent event) {
        backImage.setCursor(Cursor.HAND);
        backImage.setOpacity(1.0);
    }

    @FXML
    void backMouseExited(MouseEvent event) {
        backImage.setCursor(Cursor.DEFAULT);
        backImage.setOpacity(0.0);
    }

    @FXML
    void submitMouseClicked(MouseEvent event) {
        login();
        submitImage.setCursor(Cursor.DEFAULT);
        submitImage.setOpacity(0.0);
    }

    @FXML
    void submitMouseEntered(MouseEvent event) {
        submitImage.setCursor(Cursor.HAND);
        submitImage.setOpacity(1.0);
    }

    @FXML
    void submitMouseExited(MouseEvent event) {
        submitImage.setCursor(Cursor.DEFAULT);
        submitImage.setOpacity(0.0);
    }

    {
        Main.getScene().setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                login();
            }
        });
    }

}