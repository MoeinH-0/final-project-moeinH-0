package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.FlagZombie;
import Model.Zombie.NormalZombie;
import Model.Zombie.Zombie;
import javafx.application.Platform;
import javafx.scene.image.ImageView;

public class FlagZombieController extends ZombieController{


    private final FlagZombie zombie;
    private int changedImageCount = 0;

    public FlagZombieController(FlagZombie zombie) {
        super(zombie);
        this.zombie = zombie;
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();
        zombieImageView.setImage(zombie.getFlagZombieImage());
        walkImage = zombie.getFlagZombieImage();
        attackImage = zombie.getFlagZombieAttackImage();
        super.checkPlants();
        super.moveZombie();
    }

    @Override
    protected void changeZombieImage() {
        if (zombie.getHealth() <= 100 && changedImageCount == 0) {
            changedImageCount++;
            new Thread(() -> {
                attackImage = zombie.getFlagZombieLostHeadAttackImage();
                walkImage = zombie.getFlagZombieLostHeadImage();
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
                    zombieImageView.setImage( zombie.getFlagZombieLostHeadImage());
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
