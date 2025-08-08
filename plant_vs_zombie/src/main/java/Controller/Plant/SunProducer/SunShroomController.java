package Controller.Plant.SunProducer;

import Controller.Game.GameController;
import Controller.Game.MapController;
import Controller.Other.Distance;
import Controller.Other.ImageController;
import Controller.Plant.PlantController;
import Model.Map.Card.SunShroomCard;
import Model.Plant.SunProducer.SunShroom;
import Model.Plant.SunProducer.Sunflower;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

public class SunShroomController extends PlantController {

    private final SunShroom plant;
    private Timeline sunProducerTimeLine;
    private int sunAmount;
    private int width = 60;
    private int height = 60;
    private int fromX1 = 10;
    private int fromY1 = 10;
    private int toX1 = 30;
    private int toY1 = -10;
    private int toX2 = 30;
    private int toY2=  70;

    public SunShroomController(SunShroom plant) {
        super(plant);
        this.plant = plant;
        sunAmount = this.plant.getSunGenerateAmount();
     }

    @Override
    public void activePlant() {
        setImagView();

        if (gameController.getCurrentLevel().
                getChapterNumber() == 1){
            plantImageView.setImage(plant.getSleepImage());
            return;
        }

        generateSun();
        growSunShroom();
    }

    private void growSunShroom() {
        Timeline growTimeLine = new Timeline(
                new KeyFrame(Duration.seconds(plant.getGrowTime()), e -> {
                    plantImageView.setImage(plant.getGrowImage());
                    sunAmount = plant.getSunAmountAfterGrow();
                    width = 100;
                    height = 100;
                    fromX1 = 10;
                    fromY1 = 0;
                    toX1 = 20;
                    toY1 = -50;
                    toX2 = 40;
                    toY2=  80;
                    sunProducerTimeLine.stop();
                    generateSun();
                })
        );
        growTimeLine.setCycleCount(1);
        growTimeLine.play();
    }

    private void generateSun() {

        AnchorPane anchorPane =
                gameController.getAnchorPane();

        sunProducerTimeLine = new Timeline(


                new KeyFrame(Duration.seconds(plant.getSunGenerateTime()), e -> {

                    ImageView sun =
                            new ImageView(MapController.getMaoController().
                                    getMapInfo().getSunImage());
                    sun.setFitWidth(width);
                    sun.setFitHeight(height);
                    sun.setPreserveRatio(true);
                    ImageController.setHandCursorOnHover(sun);

                    Platform.runLater(() -> {


                        ColorAdjust flash = new ColorAdjust();
                        plantImageView.setEffect(flash);

                        Timeline timeline = new Timeline(
                                new KeyFrame(Duration.ZERO, new KeyValue(flash.brightnessProperty(), 0)),
                                new KeyFrame(Duration.seconds(.7), new KeyValue(flash.brightnessProperty(), 0.25))
                        );

                        timeline.setOnFinished(e1 -> flash.setBrightness(0));
                        timeline.play();

                        TranslateTransition transition =
                                new TranslateTransition(
                                        Duration.millis(300), sun);
                        transition.setFromX(plantImageView.getLayoutX() + fromX1);
                        transition.setFromY(plantImageView.getLayoutY() + fromY1);
                        transition.setToX(plantImageView.getLayoutX() + toX1);
                        transition.setToY(plantImageView.getLayoutY() + toY1);
                        transition.setInterpolator(Interpolator.LINEAR);
                        anchorPane.getChildren().add(sun);
                        plantImageView.toFront();
                        transition.play();

                        transition.setOnFinished(event -> {

                            TranslateTransition transition2 =
                                    new TranslateTransition(
                                            Duration.millis(550), sun);
                            transition2.setFromX(sun.getTranslateX());
                            transition2.setFromY(sun.getTranslateY());
                            transition2.setToX(sun.getTranslateX() + toX2);
                            transition2.setToY(sun.getTranslateY() + toY2);
                            transition2.setInterpolator(Interpolator.LINEAR);
                            sun.toFront();
                            transition2.play();

                            transition2.setOnFinished(e1 -> {
                                PauseTransition pause = new PauseTransition(Duration.seconds(4));
                                pause.setOnFinished(e2 -> {
                                    anchorPane.getChildren().remove(sun);
                                });
                                pause.play();
                            });
                        });

                        sun.setOnMouseClicked(event -> {
                            transition.stop();
                            TranslateTransition transition1 =
                                    new TranslateTransition(Duration.millis
                                            (((Distance.getDistance
                                                    (sun.getTranslateX(), sun.getTranslateY(),
                                                            50, 50)) / 800) * 1000), sun);
                            transition1.setFromX(sun.getTranslateX());
                            transition1.setFromY(sun.getTranslateY());
                            transition1.setToX(50);
                            transition1.setToY(50);
                            transition1.setInterpolator(Interpolator.LINEAR);
                            transition1.play();

                            transition1.setOnFinished(event2 -> {
                                anchorPane.getChildren().remove(sun);
                                gameController.setSunAmount(gameController.getSunAmount() + this.sunAmount);
                            });
                        });
                    });
                })
        );
        sunProducerTimeLine.setCycleCount(Animation.INDEFINITE);
        sunProducerTimeLine.play();
    }

    @Override
    protected void removePlant() {
        GameController.getGameController().
                removePlant(plant.getRow(), plant.getColumn());
        sunProducerTimeLine.stop();
    }
}
