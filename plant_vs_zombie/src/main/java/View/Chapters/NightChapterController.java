package View.Chapters;

import Controller.Game.GameController;
import Main.Main;
import Model.Account.Player;
import Model.Database.DataBase;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.sql.SQLException;

public class NightChapterController {

    Player player;

    {
        try {
            player = DataBase.getDataBase().
                    getCurrentPlayer();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private ImageView backImage;

    @FXML
    private ImageView level1Image;

    @FXML
    private ImageView level2Image;

    @FXML
    private ImageView level2UnlockImage;

    @FXML
    private ImageView level3Image;

    @FXML
    private ImageView level3UnlockImage;

    @FXML
    private ImageView normalDayImage;

    @FXML
    void initialize() {

        backImage.setOnMouseEntered((event) -> {
            backImage.setCursor(Cursor.HAND);
            backImage.setOpacity(1.0);
        });

        backImage.setOnMouseExited((event) -> {
            backImage.setCursor(Cursor.DEFAULT);
            backImage.setOpacity(0.0);
        });

        backImage.setOnMouseClicked((event) -> {
            backImage.setCursor(Cursor.DEFAULT);
            backImage.setOpacity(0.0);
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
        });

        normalDayImage.setOnMouseEntered((event) -> {
            normalDayImage.setCursor(Cursor.HAND);
            normalDayImage.setOpacity(0.0);
        });

        normalDayImage.setOnMouseExited((event) -> {
            normalDayImage.setCursor(Cursor.DEFAULT);
            normalDayImage.setOpacity(1.0);
        });

        normalDayImage.setOnMouseClicked((event) -> {
            normalDayImage.setCursor(Cursor.DEFAULT);
            normalDayImage.setOpacity(0.0);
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
        });

        level1Image.setOnMouseEntered((event) -> {
            level1Image.setCursor(Cursor.HAND);
            level1Image.setOpacity(1.0);
        });
        level1Image.setOnMouseExited((event) -> {
            level1Image.setCursor(Cursor.DEFAULT);
            level1Image.setOpacity(0.0);
        });
        level1Image.setOnMouseClicked((event) -> {
            level1Image.setCursor(Cursor.DEFAULT);
            level1Image.setOpacity(0.0);
            try {
                GameController.getGameController().startGame(2, 1);
            } catch (SQLException | IOException e) {
                throw new RuntimeException(e);
            }
        });

        if (player.getLevel() > 1) {
            level2UnlockImage.setVisible(true);

            level2Image.setOnMouseEntered((event) -> {
                level2Image.setCursor(Cursor.HAND);
                level2Image.setOpacity(1.0);
            });

            level2Image.setOnMouseExited((event) -> {
                level2Image.setCursor(Cursor.DEFAULT);
                level2Image.setOpacity(0.0);
            });

            level2Image.setOnMouseClicked((event) -> {
                level2Image.setCursor(Cursor.DEFAULT);
                level2Image.setOpacity(0.0);
                try {
                    GameController.getGameController().startGame(2, 2);
                } catch (SQLException | IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        if (player.getLevel() > 2) {
            level3UnlockImage.setVisible(true);

            level3Image.setOnMouseEntered((event) -> {
                level3Image.setCursor(Cursor.HAND);
                level3Image.setOpacity(1.0);
            });

            level3Image.setOnMouseExited((event) -> {
                level3Image.setCursor(Cursor.DEFAULT);
                level3Image.setOpacity(0.0);
            });

            level3Image.setOnMouseClicked((event) -> {
                level3Image.setCursor(Cursor.DEFAULT);
                level3Image.setOpacity(0.0);
                try {
                    GameController.getGameController().startGame(2, 3);
                } catch (SQLException | IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}
