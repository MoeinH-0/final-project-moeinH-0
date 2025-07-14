package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.NormalZombie;
import Model.Zombie.Zombie;

public class NormalZombieController extends ZombieController{

    public NormalZombieController(NormalZombie normalZombie) {
        super(normalZombie);
    }

    @Override
    public void activeZombie() {
        setPlantsInRow();
        setAnchorPane();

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
