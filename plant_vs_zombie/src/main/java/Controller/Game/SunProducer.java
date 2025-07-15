package Controller.Game;

import Controller.Other.Distance;
import Controller.Other.ImageController;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.util.Random;

public class SunProducer {

    private static SunProducer sunProducer;
    private AnchorPane anchorPane;
    GameController gameController = GameController.getGameController();

    private SunProducer() {
    }

    public static SunProducer getInstance() {
        if (sunProducer == null)
            sunProducer = new SunProducer();
        return sunProducer;
    }

    private Timeline sunProducerTimeLine;


    public void start() {

        anchorPane =
                gameController.getAnchorPane();

        sunProducerTimeLine = new Timeline(
                new KeyFrame(Duration.seconds(Math.random() * 5.0 + 7.5), e -> {

                    ImageView sun =
                            new ImageView(MapController.getMaoController().
                                    getMapInfo().getSunImage());
                    sun.setFitWidth(100);
                    sun.setFitHeight(100);
                    sun.setPreserveRatio(true);
                    ImageController.setHandCursorOnHover(sun);

                    Random random = new Random();
                    int posX = random.nextInt(901) + 300;
                    int toY = random.nextInt(500) + 250;

                    Platform.runLater(() -> {

                        TranslateTransition transition =
                                new TranslateTransition(
                                        Duration.millis(((double) (toY - 120) / 85) * 1000), sun);
                        transition.setFromX(posX);
                        transition.setFromY(120);
                        transition.setToX(posX);
                        transition.setToY(toY);
                        transition.setInterpolator(Interpolator.LINEAR);
                        anchorPane.getChildren().add(sun);
                        transition.play();
                        transition.setOnFinished(event -> {

                            PauseTransition pause = new PauseTransition(Duration.seconds(4));
                            pause.setOnFinished(e2 -> {
                                anchorPane.getChildren().remove(sun);
                            });
                            pause.play();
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

    public void stop() {
        sunProducerTimeLine.stop();
    }
}