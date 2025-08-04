package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.ConeHeadZombie;
import Model.Zombie.FlagZombie;
import Model.Zombie.Zombie;
import javafx.application.Platform;
import javafx.scene.image.ImageView;

public class ConeHeadZombieController extends ZombieController {

    private final ConeHeadZombie zombie;
    private int changedImageCount = 0;

    public ConeHeadZombieController(ConeHeadZombie zombie) {
        super(zombie);
        this.zombie = zombie;
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();
        zombieImageView.setImage(zombie.getConeHeadZombieImage());
        walkImage = zombie.getConeHeadZombieImage();
        attackImage = zombie.getConeHeadZombieAttackImage();
        super.checkPlants();
        super.moveZombie();
    }

    @Override
    protected void changeZombieImage() {
        if (zombie.getHealth() <= 200 && changedImageCount == 0){
            changedImageCount++;

            attackImage = zombie.getAttackImage();
            walkImage = zombie.getZombieImage();
            Platform.runLater(() ->
                    zombieImageView.setImage( zombie.getZombieImage()));

        }
        else if (zombie.getHealth() <= 100 && changedImageCount == 1) {
            changedImageCount++;
            new Thread(() -> {
                attackImage = zombie.getLostHeadAttackImage();
                walkImage = zombie.getLostHeadImage();
                Platform.runLater(() ->
                        zombieImageView.setImage( zombie.getLostHeadImage()));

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
