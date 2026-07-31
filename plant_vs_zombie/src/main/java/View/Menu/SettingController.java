package View.Menu;

import Controller.Account.PlayerController;
import Controller.Sound.SoundController;
import Main.Main;
import Model.Database.DataBase;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.sql.SQLException;

public class SettingController {

    PlayerController player;
    DataBase dataBase;
    {
        try {
            player = PlayerController.getPlayerController();
            dataBase = DataBase.getDataBase();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private ImageView backImage;

    @FXML
    private ImageView emailChangeImage;

    @FXML
    private ImageView muteImag;

    @FXML
    private ImageView passwordChangeImage;

    @FXML
    private ImageView usernameChangeImage;

    @FXML
    private TextField usernameField;

    @FXML
    private TextField passwordField;

    @FXML
    private TextField emailField;

    @FXML
    void initialize() {
        usernameField.setText
                (dataBase.getCurrentPlayer().getUsername());
        passwordField.setText
                (dataBase.getCurrentPlayer().getPassword());
        emailField.setText
                (dataBase.getCurrentPlayer().getEmail());
    }

    @FXML
    void backMoseExited(MouseEvent event) {
        backImage.setCursor(Cursor.DEFAULT);
        backImage.setOpacity(0.0);
    }

    @FXML
    void backMouseClicked(MouseEvent event) {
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
        backImage.setCursor(Cursor.DEFAULT);
        backImage.setOpacity(0.0);
    }

    @FXML
    void backMouseEntered(MouseEvent event) {
        backImage.setCursor(Cursor.HAND);
        backImage.setOpacity(1.0);
    }

    @FXML
    void emailChangeMoseExited(MouseEvent event) {
        emailChangeImage.setCursor(Cursor.DEFAULT);
        emailChangeImage.setOpacity(0.0);
    }

    @FXML
    void emailChangeMouseClicked(MouseEvent event) {
        emailChangeImage.setCursor(Cursor.DEFAULT);
        emailChangeImage.setOpacity(0.0);
        try {
            if (!player.updateEmail(emailField.getText()).equals("Success"))
                return;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        emailField.setText(dataBase.getCurrentPlayer().getEmail());
    }

    @FXML
    void emailChangeMouseEntered(MouseEvent event) {
        emailChangeImage.setCursor(Cursor.HAND);
        emailChangeImage.setOpacity(1.0);
    }

    @FXML
    void muteMoseExited(MouseEvent event) {
        muteImag.setCursor(Cursor.DEFAULT);
    }

    @FXML
    void muteMouseClicked(MouseEvent event) {
        SoundController soundController =
                SoundController.getInstance();
        if (soundController.isMusicPlaying()){
            muteImag.setCursor(Cursor.DEFAULT);
            muteImag.setOpacity(1.0);
            soundController.pause();
        }else {
            muteImag.setCursor(Cursor.DEFAULT);
            muteImag.setOpacity(0.0);
            soundController.play();
        }
    }

    @FXML
    void muteMouseEntered(MouseEvent event) {
        muteImag.setCursor(Cursor.HAND);
    }

    @FXML
    void passwordChangeMoseExited(MouseEvent event) {
        passwordChangeImage.setCursor(Cursor.DEFAULT);
        passwordChangeImage.setOpacity(0.0);
    }

    @FXML
    void passwordChangeMouseClicked(MouseEvent event) {
        passwordChangeImage.setCursor(Cursor.DEFAULT);
        passwordChangeImage.setOpacity(0.0);
        try {
            player.updatePassword(passwordField.getText());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        passwordField.setText(dataBase.getCurrentPlayer().getPassword());
    }

    @FXML
    void passwordChangeMouseEntered(MouseEvent event) {
        passwordChangeImage.setCursor(Cursor.HAND);
        passwordChangeImage.setOpacity(1.0);
    }

    @FXML
    void usernameChangeMoseExited(MouseEvent event) {
        usernameChangeImage.setCursor(Cursor.DEFAULT);
        usernameChangeImage.setOpacity(0.0);
    }

    @FXML
    void usernameChangeMouseClicked(MouseEvent event) {
        usernameField.setCursor(Cursor.DEFAULT);
        usernameField.setOpacity(0.0);
        try {
            if (!player.updateUsername(usernameField.getText()).equals("Success"))
                return;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        usernameField.setText(dataBase.getCurrentPlayer().getUsername());
    }

    @FXML
    void usernameChangeMouseEntered(MouseEvent event) {
        usernameChangeImage.setCursor(Cursor.HAND);
        usernameChangeImage.setOpacity(1.0);
    }

}
