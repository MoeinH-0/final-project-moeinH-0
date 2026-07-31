package Controller.Zombie;

import Controller.Game.GameController;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.scene.effect.Blend;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.ColorInput;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.io.IOException;
import java.util.ArrayList;

public abstract class ZombieController {

    protected final Zombie zombie;
    protected ArrayList<Plant> plants;
    protected AnchorPane anchorPane;
    protected final ImageView zombieImageView;
    protected boolean isZombieDead = false;
    protected boolean isZombieAttacking = false;
    protected TranslateTransition movingTransition;
    protected Image attackImage;
    protected Image walkImage;

    public ZombieController(Zombie zombie) {
        this.zombie = zombie;
        zombieImageView = new ImageView();
    }

    public abstract void activeZombie();

    protected abstract void changeZombieImage();

    protected void moveZombie() {

        zombieImageView.setFitWidth(250);
        zombieImageView.setFitHeight(250);
        zombieImageView.setPreserveRatio(true);

        Platform.runLater(() -> {
            anchorPane.getChildren().add(zombieImageView);
            movingTransition =
                    new TranslateTransition
                            (Duration.seconds((zombie.getXPosition() - 250)
                                    / (zombie.getSpeed() * 121)), zombieImageView);

            movingTransition.setFromX(zombie.getXPosition());
            movingTransition.setFromY(zombie.getInitialYPos()[zombie.getRow()]);
            movingTransition.setToX(250);
            movingTransition.setToY(zombie.getInitialYPos()[zombie.getRow()]);
            movingTransition.setInterpolator(Interpolator.LINEAR);
            movingTransition.setCycleCount(1);
            movingTransition.play();
            updateZombieXPosition();
            movingTransition.setOnFinished(event -> {
                try {
                    if (zombie.getXPosition() <= 300)
                        GameController.getGameController().endGame(false);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        });

    }

    protected void checkPlants() {
        new Thread(() -> {
            while (!isZombieDead && GameController.getGameController().isGameRunning()) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                if (isZombieAttacking)
                    continue;

                for (Plant plant : plants) {
                    if (zombie.getXPosition() - plant.getPosX() < -10 && zombie.getXPosition() - plant.getPosX() > -180) {
                        attackPlants(plant);
                        isZombieAttacking = true;
                        break;
                    }
                }
            }
        }).start();
    }

    private void attackPlants(Plant plant) {
        zombieImageView.setImage(attackImage);
        movingTransition.pause();
        new Thread(() -> {
            while (!isZombieDead &&
                    GameController.getGameController().isGameRunning() &&
                    !plant.isPlantDead()) {

                plant.getController().takeDamage(zombie.getDamage());
                try {
                    Thread.sleep((long) (zombie.getAttackCooldown() * 1000));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            zombieImageView.setImage(walkImage);
            movingTransition.play();
            isZombieAttacking = false;

        }).start();
    }

    public void burnZombie() {
        movingTransition.pause();
        new Thread(() -> {
            Platform.runLater(() -> {
                Image image = zombie.getBurnImage();
                zombieImageView.setImage(image);
                zombieImageView.setFitWidth(300);
                zombieImageView.setFitHeight(300);
            });
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            removeZombie();
        }).start();
    }

    public synchronized void freezeZombie(int time) {

        new Thread(() -> {

            movingTransition.pause();

            ColorInput blueMask = new ColorInput(0, 0,
                    zombieImageView.getFitWidth(),
                    zombieImageView.getFitHeight(), Color.BLUE);

            Blend blueBlend = new Blend(BlendMode.SRC_ATOP);
            blueBlend.setOpacity(0.5);
            blueBlend.setTopInput(blueMask);

            Platform.runLater(() -> zombieImageView.setEffect(blueBlend));
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (!isZombieDead)
                movingTransition.play();

            Platform.runLater(() -> zombieImageView.setEffect(null));
        }).start();
    }

    public synchronized void takeDamage(int amount) {
        zombie.setHealth(zombie.getHealth() - amount);
        changeZombieImage();
        if (zombie.getHealth() <= 0)
            dieZombie();

    }

    public synchronized void takeSpecialDamage(int amount) {
        zombie.setHealth(zombie.getHealth() - amount);
        changeZombieImage();
        if (zombie.getHealth() <= 0)
            dieZombie();
    }

    public synchronized void predictDamage(int amount) {
        zombie.setPredictedHealth(zombie.getPredictedHealth() - amount);
    }

    public void removeZombie() {
        isZombieDead = true;
        movingTransition.stop();
        Platform.runLater(() -> {
            anchorPane.getChildren().remove(zombieImageView);
        });
        GameController.getGameController().
                getCurrentZombies(zombie.getRow()).remove(zombie);
    }


    protected void updateZombieXPosition() {
        new Thread(() -> {
            while (!isZombieDead) {
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                zombie.setXPosition(zombieImageView.getTranslateX());
            }
        }).start();
    }

    protected abstract void setPlantsInRow();

    protected abstract void setAnchorPane();

    protected abstract void dieZombie();
}
