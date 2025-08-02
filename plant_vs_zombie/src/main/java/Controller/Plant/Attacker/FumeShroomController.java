package Controller.Plant.Attacker;

import Controller.Game.GameController;
import Controller.Plant.PlantController;
import Model.Map.Card.FumeShroomCard;
import Model.Plant.Attacker.FumeShroom;
import Model.Plant.Plant;
import Model.Zombie.Zombie;

import java.util.ArrayList;

public class FumeShroomController extends PlantController {

    private final FumeShroom plant;
    private ArrayList<Zombie> zombies;

    public FumeShroomController(FumeShroom plant) {
        super(plant);
        this.plant = plant;
    }

    @Override
    public void activePlant() {
        getZombies();
    }

    private void getZombies(){
        zombies = GameController.
                getGameController().
                getCurrentZombies(plant.getRow());
    }
}
