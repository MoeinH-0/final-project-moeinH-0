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

    public NormalZombieController(NormalZombie normalZombie) {
        super(normalZombie);
        zombie = normalZombie;
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();
        zombieImageView.setImage(zombie.getZombie2Image());
        super.moveZombie();


    }

    @Override
    protected void changeZombieImage() {
    }

    @Override
    protected void attackPlants() {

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
