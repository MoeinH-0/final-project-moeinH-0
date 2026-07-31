package View.Menu;

import Controller.Account.PlayerController;
import Main.Main;
import Model.Database.DataBase;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class ScoreboardController {

    PlayerController playerController;
    DataBase dataBase;

    {
        try {
            playerController =
                    PlayerController.getPlayerController();
            dataBase = DataBase.getDataBase();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private ImageView back;

    @FXML
    private VBox scoreboardVbox;

    @FXML
    void backClicked(MouseEvent event) {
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
        back.setCursor(Cursor.DEFAULT);
        back.setOpacity(0.0);
    }

    @FXML
    void backMouseEntered(MouseEvent event) {
        back.setCursor(Cursor.HAND);
        back.setOpacity(1.0);
    }

    @FXML
    void backMouseExited(MouseEvent event) {
        back.setCursor(Cursor.DEFAULT);
        back.setOpacity(0.0);
    }

    @FXML
    void initialize() {
        ArrayList<String[]> playersInfo;
        try {
            playersInfo = playerController.showScoreBoard();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        for (int i = 0; i < playersInfo.size(); i++){
            boolean isCurrentPlayer = false;
            String[] playerInfo = playersInfo.get(i);

            if (playerInfo[0].equals
                    (dataBase.getCurrentPlayer().getUsername()))
                isCurrentPlayer = true;

            BuildScoreboard.setPlayersInfo
                    (playerInfo[0],playerInfo[1],playerInfo[2],
                            playerInfo[3],isCurrentPlayer);

            FXMLLoader fxmlLoader = new FXMLLoader
                    (getClass().getResource
                            ("/fxml/Menu/BuildScoreboard.fxml"));
            Pane pane;
            try {
                pane = fxmlLoader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            scoreboardVbox.getChildren().add(pane);
        }
    }
}
