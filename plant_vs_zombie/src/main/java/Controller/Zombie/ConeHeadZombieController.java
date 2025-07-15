package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.ConeHeadZombie;
import Model.Zombie.Zombie;

public class ConeHeadZombieController extends ZombieController {

    public ConeHeadZombieController(ConeHeadZombie zombie) {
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
