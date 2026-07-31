package Controller.Zombie;

import Controller.Game.GameController;
import Controller.Game.SunProducer;
import Controller.Other.ImageController;
import Model.Map.MapInfo;
import Model.Zombie.NormalZombie;
import Model.Zombie.Zombie;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class NormalZombieController extends ZombieController {

    private final NormalZombie zombie;
    private int changedImageCount = 0;

    public NormalZombieController(NormalZombie normalZombie) {
        super(normalZombie);
        zombie = normalZombie;
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();
        zombieImageView.setImage(zombie.getZombie2Image());
        walkImage = zombie.getZombie2Image();
        attackImage = zombie.getAttackImage();
        super.checkPlants();
        super.moveZombie();
    }

    @Override
    protected void changeZombieImage() {
        if (zombie.getHealth() <= 100 && changedImageCount == 0) {
            changedImageCount++;
                new Thread(() -> {
                    attackImage = zombie.getLostHeadAttackImage();
                    walkImage = zombie.getLostHeadImage();
                    ImageView headImageView =
                            new ImageView();
                    headImageView.setFitWidth(250);
                    headImageView.setFitHeight(250);
                    headImageView.setPreserveRatio(true);
                    headImageView.setLayoutX(zombieImageView.getTranslateX() + 50);
                    headImageView.setLayoutY(zombieImageView.getTranslateY() + 10);

                    Platform.runLater(() -> {
                        headImageView.setImage(zombie.getHeadImage());
                        anchorPane.getChildren().add(headImageView);
                        zombieImageView.setImage(zombie.getLostHeadImage());
                    });

                    try {
                        Thread.sleep(600);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    Platform.runLater(() -> {
                        anchorPane.getChildren().remove(headImageView);
                    });

                }).start();
            }
    }

    @Override
    protected void dieZombie() {

        new Thread(() -> {
            movingTransition.stop();
            Platform.runLater(() -> zombieImageView.setImage(zombie.getDieImage()));
            isZombieDead = true;
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            removeZombie();
        }).start();
    }


    @Override
    protected void setPlantsInRow() {
        plants =
                GameController.getGameController().
                        getCurrentPlants(zombie.getRow());
    }

    @Override
    protected void setAnchorPane() {
        anchorPane =
                GameController.
                        getGameController().getAnchorPane();
    }
}
