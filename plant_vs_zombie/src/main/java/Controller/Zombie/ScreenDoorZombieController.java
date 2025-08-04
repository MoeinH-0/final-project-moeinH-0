package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.ConeHeadZombie;
import Model.Zombie.ScreenDoorZombie;
import Model.Zombie.Zombie;
import javafx.application.Platform;
import javafx.scene.image.ImageView;

public class ScreenDoorZombieController extends ZombieController{


    private final ScreenDoorZombie zombie;
    private boolean hasHead = true;
    private boolean hasDoor = true;

    public ScreenDoorZombieController(ScreenDoorZombie zombie) {
        super(zombie);
        this.zombie = zombie;
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();
        zombieImageView.setImage(zombie.getScreenDoorZombieImage());
        walkImage = zombie.getScreenDoorZombieImage();
        attackImage = zombie.getScreenDoorZombieAttackImage();
        super.checkPlants();
        super.moveZombie();
    }

    @Override
    protected void changeZombieImage() {
        if (zombie.getDoorHealth() <= 0 && hasDoor){
            hasDoor = false;
            if (hasHead){
                attackImage = zombie.getAttackImage();
                walkImage = zombie.getZombieImage();
                Platform.runLater(() ->
                        zombieImageView.setImage( zombie.getZombieImage()));
            }else{
                attackImage = zombie.getLostHeadAttackImage();
                walkImage = zombie.getLostHeadImage();
                Platform.runLater(() ->
                        zombieImageView.setImage( zombie.getLostHeadImage()));
            }

        }
        else if (zombie.getHealth() <= 100 && hasHead) {
            hasHead = false;
            if (hasDoor){
                attackImage = zombie.getScreenDoorZombieLostHeadAttackImage();
                walkImage = zombie.getScreenDoorZombieLostHeadImage();
                Platform.runLater(() ->
                        zombieImageView.setImage
                                (zombie.getScreenDoorZombieLostHeadImage()));
            }else {
                attackImage = zombie.getLostHeadAttackImage();
                walkImage = zombie.getLostHeadImage();
                Platform.runLater(() ->
                        zombieImageView.setImage( zombie.getLostHeadImage()));
            }
            new Thread(() -> {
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
    public synchronized void takeDamage(int amount) {
        if (hasDoor)
            zombie.setDoorHealth(zombie.getDoorHealth() - amount);
        else
            zombie.setHealth(zombie.getHealth() - amount);
        changeZombieImage();
        if (zombie.getHealth() <= 0)
            dieZombie();
    }

    @Override
    public synchronized void predictDamage(int amount) {
        if (!hasDoor)
            zombie.setPredictedHealth(zombie.getPredictedHealth() - amount);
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
