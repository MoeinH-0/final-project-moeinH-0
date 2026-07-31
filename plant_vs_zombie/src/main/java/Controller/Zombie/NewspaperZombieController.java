package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.NewspaperZombie;
import Model.Zombie.NormalZombie;
import Model.Zombie.Zombie;
import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.io.IOException;

public class NewspaperZombieController extends ZombieController {

    private final NewspaperZombie zombie;
    private int changedImageCount = 0;

    public NewspaperZombieController(NewspaperZombie zombie) {
        super(zombie);
        this.zombie = zombie;
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();
        zombieImageView.setImage(zombie.getHeadWalk1Image());
        walkImage = zombie.getHeadWalk1Image();
        attackImage = zombie.getHeadAttack1Image();
        super.checkPlants();
        moveZombie();
    }

    @Override
    protected void moveZombie() {
        zombieImageView.setFitWidth(310);
        zombieImageView.setFitHeight(310);
        zombieImageView.setPreserveRatio(true);

        Platform.runLater(() -> {
            anchorPane.getChildren().add(zombieImageView);
            movingTransition =
                    new TranslateTransition
                            (Duration.seconds((zombie.getXPosition() - 250)
                                    / (zombie.getSpeed() * 121)), zombieImageView);

            movingTransition.setFromX(zombie.getXPosition());
            movingTransition.setFromY(zombie.getInitialYPos()[zombie.getRow()] - 15);
            movingTransition.setToX(250);
            movingTransition.setToY(zombie.getInitialYPos()[zombie.getRow()] - 15);
            movingTransition.setInterpolator(Interpolator.LINEAR);
            movingTransition.setCycleCount(1);
            movingTransition.play();
            movingTransition.setOnFinished(e -> {
                try {
                    if (zombie.getXPosition() <= 250)
                        GameController.getGameController().endGame(false);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                updateZombieXPosition();
            });
        });
    }

    @Override
    protected void changeZombieImage() {
        if (zombie.getHealth() <= 250 && changedImageCount == 0) {
            changedImageCount++;
            new Thread(() -> {
                attackImage = zombie.getHeadAttack0Image();
                walkImage = zombie.getHeadWalk0Image();
                movingTransition.pause();
                Platform.runLater(() ->
                        zombieImageView.setImage(zombie.getLostNewspaperImage()));

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                Platform.runLater(() -> {
                    zombieImageView.setImage(zombie.getHeadWalk0Image());
                    movingTransition =
                            new TranslateTransition
                                    (Duration.seconds((zombieImageView.getTranslateX() - 250)
                                            / (zombie.getSecondSpeed() * 121)), zombieImageView);

                    movingTransition.setFromX(zombieImageView.getTranslateX());
                    movingTransition.setFromY(zombieImageView.getTranslateY());
                    movingTransition.setToX(250);
                    movingTransition.setToY(zombieImageView.getTranslateY());
                    movingTransition.setInterpolator(Interpolator.LINEAR);
                    movingTransition.setCycleCount(1);
                    movingTransition.play();
                    movingTransition.setOnFinished(e -> {
                        try {
                            if (zombie.getXPosition() <= 250)
                                GameController.getGameController().endGame(false);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    });
                    updateZombieXPosition();
                });

            }).start();
        } else if (zombie.getHealth() <= 100 && changedImageCount == 1) {
            changedImageCount++;
            new Thread(() -> {
                attackImage = zombie.getLostHeadAttackImage();
                walkImage = zombie.getLostHeadWalkImage();
                zombieImageView.setImage(zombie.getLostHeadWalkImage());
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
                });

                try {
                    Thread.sleep(3000);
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
            zombieImageView.setImage(zombie.getDieImage());
            isZombieDead = true;
            try {
                Thread.sleep(3000);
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
