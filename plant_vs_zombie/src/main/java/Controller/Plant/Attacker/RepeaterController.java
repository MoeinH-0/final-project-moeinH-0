package Controller.Plant.Attacker;

import Controller.Game.GameController;
import Controller.Plant.PlantController;
import Model.Plant.Attacker.Repeater;
import Model.Plant.Plant;
import Model.Zombie.Zombie;

import java.util.ArrayList;

public class RepeaterController extends PlantController {

    private final Plant plant;
    private ArrayList<Zombie> zombies;

    public RepeaterController(Repeater plant) {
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
