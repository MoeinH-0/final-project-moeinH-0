package Controller.Zombie;

import Controller.Game.GameController;
import Controller.Other.ImageController;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.animation.Animation;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import Model.Zombie.Zombie;
import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.util.Duration;

import java.util.ArrayList;

public abstract class ZombieController {

    protected final Zombie zombie;
    protected ArrayList<Plant> plants;
    protected AnchorPane anchorPane;
    protected final ImageView zombieImageView;
    private boolean isZombieDead = false;
    protected TranslateTransition movingTransition;

    public ZombieController(Zombie zombie) {
        this.zombie = zombie;
        zombieImageView = new ImageView();
    }

    public abstract void activeZombie();

    protected abstract void changeZombieImage();

    protected abstract void attackPlants();

    protected void moveZombie(){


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
        });

    }

    public void burnZombie(){

    }

    public void freezeZombie() {

    }

    public void freezeZombieWithIceShroom() {

    }

    public synchronized void takeDamage(int amount){
        zombie.setHealth(zombie.getHealth() - amount);
        changeZombieImage();
        if (zombie.getHealth() <= 0)
            removeZombie();

    }

    public synchronized void takeSpecialDamage(int amount){
    }

    public synchronized void predictDamage(int amount){
        zombie.setPredictedHealth(zombie.getPredictedHealth() - amount);
    }

    public void removeZombie(){
        isZombieDead = true;
        anchorPane.getChildren().remove(zombieImageView);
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
}
