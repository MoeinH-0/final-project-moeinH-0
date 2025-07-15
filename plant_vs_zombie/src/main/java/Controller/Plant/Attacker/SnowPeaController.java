package Controller.Plant.Attacker;

import Controller.Game.GameController;
import Controller.Plant.PlantController;
import Model.Plant.Attacker.SnowPea;
import Model.Plant.Plant;
import Model.Zombie.Zombie;

import java.util.ArrayList;

public class SnowPeaController extends PlantController {

    private final Plant plant;
    private ArrayList<Zombie> zombies;

    public SnowPeaController(SnowPea plant) {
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
