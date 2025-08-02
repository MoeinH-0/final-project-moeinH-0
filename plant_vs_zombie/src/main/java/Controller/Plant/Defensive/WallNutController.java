package Controller.Plant.Defensive;

import Controller.Plant.PlantController;
import Model.Plant.Attacker.Peashooter;
import Model.Plant.Defensive.WallNut;
import javafx.application.Platform;

public class WallNutController extends PlantController {

    private final WallNut plant;

    public WallNutController(WallNut plant) {
        super(plant);
        this.plant = plant;
    }

    @Override
    public void activePlant() {

    }

    @Override
    public void takeDamage(int amount) {
        plant.setHealth(plant.getHealth() - amount);
        if (plant.getHealth() <= 0) {
            removePlant();
            isPlantDead = true;
        }
        changeImage();
    }

    private void changeImage() {
        if (plant.getHealth() <= plant.getBrokenHealth()) {
            if (plantImageView.getImage().equals(plant.getBrokenImage()))
                return;

            Platform.runLater(() -> {
                plantImageView.setImage(plant.getBrokenImage());
            });

        } else if (plant.getHealth() <= plant.getCrackedHealth()) {
            if (plantImageView.getImage().equals(plant.getCrackedImage()))
                return;

            Platform.runLater(() -> {
                plantImageView.setImage(plant.getCrackedImage());
            });
        }
    }
}
