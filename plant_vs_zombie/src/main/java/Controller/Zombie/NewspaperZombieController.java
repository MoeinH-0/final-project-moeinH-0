package Controller.Zombie;

import Controller.Game.GameController;
import Model.Zombie.NewspaperZombie;
import Model.Zombie.Zombie;

public class NewspaperZombieController extends ZombieController{

    public NewspaperZombieController(NewspaperZombie zombie) {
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
