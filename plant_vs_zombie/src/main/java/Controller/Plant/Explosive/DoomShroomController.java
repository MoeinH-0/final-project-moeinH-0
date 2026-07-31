package Controller.Plant.Explosive;

import Controller.Plant.PlantController;
import Model.Plant.Explosive.CherryBomb;
import Model.Plant.Explosive.DoomShroom;
import Model.Zombie.Zombie;
import javafx.application.Platform;

import java.util.ArrayList;

public class DoomShroomController extends PlantController {


    private final DoomShroom plant;
    private ArrayList<ArrayList<Zombie>> zombies;

    public DoomShroomController(DoomShroom plant) {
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
        changeImage();
        plantImageView.setFitHeight(430);
        plantImageView.setFitWidth(430);
        plantImageView.setLayoutX(plantImageView.getLayoutX() - 90);
        plantImageView.setLayoutY(plantImageView.getLayoutY() - 300);
        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            for (int i = 0; i < zombies.size(); i++)
                for (int j = 0; j < zombies.get(i).size(); j++) {
                    Zombie zombie = zombies.get(i).get(j);
                    if (Math.abs(zombie.getRow() - plant.getRow()) <= 1
                            &&
                            Math.abs(plant.getPosX() - zombie.getXPosition()) <=
                                    plant.getExplosionRadius() * 121)
                        zombie.getController().burnZombie();
                }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Platform.runLater(() -> {
                plantImageView.setFitHeight(100);
                plantImageView.setFitWidth(100);
                plantImageView.setLayoutX(plantImageView.getLayoutX() + 90);
                plantImageView.setLayoutY(plantImageView.getLayoutY() + 300);
                plantImageView.setImage(plant.getCraterImag());
            });
        }).start();
    }

    private void changeImage() {
        new Thread(() -> {
            try {
                Thread.sleep(20000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Platform.runLater(() -> plantImageView.setImage(plant.getFadedCraterImage()));
            try {
                Thread.sleep(20000);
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
