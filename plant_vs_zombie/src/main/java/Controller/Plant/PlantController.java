package Controller.Plant;

import Controller.Game.GameController;
import Model.Plant.Plant;

public abstract class PlantController {

    protected boolean isPlantDead;
    private final Plant plant;


    protected PlantController(Plant plant) {
        this.plant = plant;
    }


    public abstract void activePlant();

    public void takeDamage(int amount){
        plant.setHealth(plant.getHealth() - amount);
        if (plant.getHealth() <= 0)
            removePlant();
    }

    private void removePlant(){
        GameController.getGameController().
        setTileEmpty(plant.getRow(), plant.getColumn());
    }
}
