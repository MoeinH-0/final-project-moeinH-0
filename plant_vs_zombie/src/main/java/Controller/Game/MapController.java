package Controller.Game;

import Controller.Other.ImageController;
import Model.Database.DataBase;
import Model.Level.Level;
import Model.Map.Card.PlantCard;
import Model.Map.DayMap;
import Model.Map.MapInfo;
import Model.Map.NightMap;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.util.Duration;
import javafx.scene.shape.Rectangle;

import java.sql.SQLException;
import java.util.ArrayList;

public class MapController {

    private static MapController instance;
    private MapInfo mapInfo;
    private HBox cardBar;
    private Label sunAmount;
    private ImageView openedDoorImage;
    private ImageView backGround;
    private AnchorPane anchorPane;
    private ArrayList<ImageView> lawnMowers;
    private Level currentLevel;
    private ArrayList<PlantCard> cards;
    private ArrayList<ImageView> cardImageViews;


    private MapController() {

    }

    public static MapController getMaoController() {
        if (instance == null)
            instance = new MapController();
        return instance;
    }

    public ArrayList<PlantCard> buildMap(Level level) throws SQLException {
        currentLevel = level;
        if (level.getChapterNumber() == 1)
            mapInfo = DayMap.getDayMap();
        else if (level.getChapterNumber() == 2)
            mapInfo = NightMap.getNightMap();

        backGround.setImage(mapInfo.getBackground());
        openedDoorImage.setImage(mapInfo.getOpenedDoorImage());
        backGround.toBack();
        initLawnMowers();

        GameController.getGameController().setSunAmount(500);

        cards = DataBase.getDataBase().getCurrentPlayer().getOwnedCards();
        if (cards.size() <= 8) {
            cardImageViews = new ArrayList<>();
            for (PlantCard card : cards) {
                ImageView imageView = new ImageView(card.getCardImage());
                imageView.setFitWidth(67);
                imageView.setFitHeight(97);
                ImageController.setHandCursorOnHover(imageView);
                cardBar.getChildren().add(imageView);
                cardImageViews.add(imageView);
            }
            return cards;
        }
        return new ArrayList<>();
    }

    public ArrayList<PlantCard> chooseCards() {
        return new ArrayList<>();
    }

    public void endGame(boolean isWinner) {
        cardBar.getChildren().clear();
        ImageView imageView = new ImageView();
        imageView.setPreserveRatio(true);

        if (isWinner) {
            imageView.setImage(mapInfo.getWinImage());
            imageView.setFitWidth(150);
            imageView.setFitHeight(150);
        } else {
            imageView.setImage(mapInfo.getLostScreen());
            imageView.setFitWidth(500);
            imageView.setFitHeight(500);
        }
        anchorPane.getChildren().addAll(imageView);

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        anchorPane.getChildren().remove(imageView);
    }

    private void initLawnMowers() {
        lawnMowers = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            lawnMowers.add(new ImageView(mapInfo.getLawnmowerImage()));
            lawnMowers.get(i).setFitWidth(108);
            lawnMowers.get(i).setFitHeight(108);
            anchorPane.getChildren().add(lawnMowers.get(i));
        }
        lawnMowers.get(0).setLayoutX(291);
        lawnMowers.get(0).setLayoutY(159);
        lawnMowers.get(1).setLayoutX(291);
        lawnMowers.get(1).setLayoutY(275);
        lawnMowers.get(2).setLayoutX(291);
        lawnMowers.get(2).setLayoutY(422);
        lawnMowers.get(3).setLayoutX(291);
        lawnMowers.get(3).setLayoutY(555);
        lawnMowers.get(4).setLayoutX(274);
        lawnMowers.get(4).setLayoutY(703);
    }

    public void setCardBar(HBox cardBar) {
        this.cardBar = cardBar;
    }

    public void setSunAmount(Label sunAmount) {
        this.sunAmount = sunAmount;
    }


    protected void progressBarHandle() {
        ImageView emptyBar =
                new ImageView(ImageController.getImage("/map/common/FlagMeterEmpty.png"));
        ImageView fullBar =
                new ImageView(ImageController.getImage("/map/common/FlagMeterFull.png"));

        emptyBar.setFitWidth(250);
        emptyBar.setFitHeight(40);
        fullBar.setFitWidth(250);
        fullBar.setFitHeight(40);

        emptyBar.setLayoutX(1250);
        emptyBar.setLayoutY(820);
        fullBar.setLayoutX(1250);
        fullBar.setLayoutY(820);

        Rectangle rectangle = new Rectangle(250, 0, 0, 40);
        fullBar.setClip(rectangle);

        anchorPane.getChildren().addAll(emptyBar, fullBar);

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(0),
                        new KeyValue(rectangle.xProperty(), 250),
                        new KeyValue(rectangle.widthProperty(), 0)
                ),
                new KeyFrame(Duration.seconds(currentLevel.getZombies().getLast().getSpawnTime() + 10),
                        new KeyValue(rectangle.xProperty(), 0),
                        new KeyValue(rectangle.widthProperty(), 250)
                )
        );
        timeline.setCycleCount(1);
        timeline.play();


    }

    protected void showWaves() {
        new Thread(() -> {
            for (int i = 0; i < currentLevel.getWaveSpawnTimes().size(); i++) {
                int finalI = i;
                new Thread(() -> {
                    try {
                        Thread.sleep((long)
                                (currentLevel.getWaveSpawnTimes().
                                        get(finalI) * 1000));

                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    ImageView wave = new ImageView(ImageController.
                            getImage("/map/common/huge_wave_of_zombies_text.png"));
                    wave.setFitWidth(1100);
                    wave.setFitHeight(1100);
                    wave.setPreserveRatio(true);
                    wave.setLayoutX(300);
                    wave.setLayoutY(400);
                    Platform.runLater(() ->
                        anchorPane.getChildren().add(wave));
                    try {
                        Thread.sleep(6000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    Platform.runLater(() ->
                            anchorPane.getChildren().remove(wave));
                }).start();
            }

        }).start();
    }

    protected void showFinalWave() {
        new Thread(() -> {
            try {
                Thread.sleep((long)
                        (currentLevel.getFinalWaveSpawnTime()* 1000));

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            ImageView wave = new ImageView(ImageController.
                    getImage("/map/common/FinalWave.png"));
            wave.setFitWidth(750);
            wave.setFitHeight(750);
            wave.setPreserveRatio(true);
            wave.setLayoutX(450);
            wave.setLayoutY(350);
            Platform.runLater(() ->
                    anchorPane.getChildren().add(wave));
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Platform.runLater(() ->
                    anchorPane.getChildren().remove(wave));
        }).start();
    }

    public void setOpenedDoorImage(ImageView openedDoorImage) {
        this.openedDoorImage = openedDoorImage;
    }

    public void setBackGround(ImageView backGround) {
        this.backGround = backGround;
    }

    public void setAnchorPane(AnchorPane anchorPane) {
        this.anchorPane = anchorPane;
    }

    public ArrayList<ImageView> getLawnMowers() {
        return lawnMowers;
    }

    public MapInfo getMapInfo() {
        return mapInfo;
    }

    public ArrayList<ImageView> getCardImageViews() {
        return cardImageViews;
    }
}
