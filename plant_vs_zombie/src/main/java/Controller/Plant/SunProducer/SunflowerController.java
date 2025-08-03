package Controller.Plant.SunProducer;

import Controller.Game.GameController;
import Controller.Game.MapController;
import Controller.Game.SunProducer;
import Controller.Other.Distance;
import Controller.Other.ImageController;
import Controller.Plant.PlantController;
import Model.Plant.SunProducer.Sunflower;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.util.Random;

public class SunflowerController extends PlantController {

    private final Sunflower plant;
    Timeline sunProducerTimeLine;

    public SunflowerController(Sunflower plant) {
        super(plant);
        this.plant = plant;
    }

    @Override
    public void activePlant() {
        setImagView();
        generateSun();
    }

    private void generateSun() {

        AnchorPane anchorPane =
                gameController.getAnchorPane();

        sunProducerTimeLine = new Timeline(


                new KeyFrame(Duration.seconds(plant.getSunGenerateTime()), e -> {

                    ImageView sun =
                            new ImageView(MapController.getMaoController().
                                    getMapInfo().getSunImage());
                    sun.setFitWidth(100);
                    sun.setFitHeight(100);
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
                        transition.setFromX(plantImageView.getLayoutX());
                        transition.setFromY(plantImageView.getLayoutY() + 5);
                        transition.setToX(plantImageView.getLayoutX() + 10);
                        transition.setToY(plantImageView.getLayoutY() - 55);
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
                            transition2.setToX(sun.getTranslateX() + 45);
                            transition2.setToY(sun.getTranslateY() + 80);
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
                                gameController.setSunAmount(gameController.getSunAmount() + 50);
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
