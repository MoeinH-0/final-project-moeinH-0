package View.Map;

import Controller.Game.GameController;
import Controller.Game.MapController;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;

import java.sql.SQLException;

public class MapViewController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private ImageView backGround;

    @FXML
    private HBox cardBar;

    @FXML
    private ImageView openedDoorImage;

    @FXML
    private Label sunAmount;

    @FXML
    private ImageView cardBarImage;

    @FXML
    void initialize() throws SQLException {

        MapController.getMaoController().setOpenedDoorImage(openedDoorImage);
        MapController.getMaoController().setCardBar(cardBar);
        MapController.getMaoController().setSunAmount(sunAmount);
        MapController.getMaoController().setBackGround(backGround);
        MapController.getMaoController().setAnchorPane(anchorPane);
        GameController.getGameController().setSunAmountLabel(sunAmount);
        GameController.getGameController().setAnchorPane(anchorPane);
        if (!keepFrontCardBar.isAlive()) {
            keepFrontCardBar.start();
        }
    }

    Thread keepFrontCardBar = new Thread(() -> {
        while (true) {
            if (GameController.getGameController().isGameRunning()) {
                Platform.runLater(() -> {
                    cardBar.toFront();
                });
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });
}
