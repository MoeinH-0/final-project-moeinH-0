package Controller.Plant.Explosive;

import Controller.Plant.PlantController;
import Model.Plant.Explosive.CherryBomb;
import Model.Plant.Explosive.IceShroom;
import Model.Zombie.Zombie;
import javafx.application.Platform;

import java.util.ArrayList;

public class IceShroomController extends PlantController {


    private final IceShroom plant;
    private ArrayList<ArrayList<Zombie>> zombies;

    public IceShroomController(IceShroom plant) {
        super(plant);
        this.plant = plant;
    }

    @Override
    public void activePlant() {
        setImagView();


        if (gameController.getCurrentLevel().
                getChapterNumber() == 1){
            plantImageView.setImage(plant.getSleepImage());
            return;
        }

        getZombies();
        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Platform.runLater(() -> {
                plantImageView.setImage(plant.getFrozenImage());
            });
            for (ArrayList<Zombie> zombieArrayList : zombies)
                for (Zombie zombie : zombieArrayList) {
                    zombie.getController().freezeZombie(3000);
                }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            removePlant();
        }).start();
    }

    private void getZombies() {
        zombies = new ArrayList<>();
        zombies.add(gameController.getCurrentZombies(0));
        zombies.add(gameController.getCurrentZombies(1));
        zombies.add(gameController.getCurrentZombies(2));
        zombies.add(gameController.getCurrentZombies(3));
        zombies.add(gameController.getCurrentZombies(4));
    }
}
