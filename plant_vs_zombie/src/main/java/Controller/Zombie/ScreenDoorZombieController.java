package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.ScreenDoorZombie;
import Model.Zombie.Zombie;

public class ScreenDoorZombieController extends ZombieController{


    public ScreenDoorZombieController(ScreenDoorZombie zombie) {
        super(zombie);
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();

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
