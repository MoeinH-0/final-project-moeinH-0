package Controller.Plant.Defensive;

import Controller.Plant.PlantController;
import Model.Plant.Attacker.Peashooter;
import Model.Plant.Defensive.WallNut;
import javafx.application.Platform;

public class WallNutController extends PlantController {

    private final WallNut plant;
    private int changedImageCount = 0;

    public WallNutController(WallNut plant) {
        super(plant);
        this.plant = plant;
    }

    @Override
    public void activePlant() {
        setImagView();
    }

    @Override
    public void takeDamage(int amount) {
        plant.setHealth(plant.getHealth() - amount);
        if (plant.getHealth() <= 0) {
            removePlant();
            plant.setPlantDead();
        }
        changeImage();
    }

    private void changeImage() {
        if (plant.getHealth() <= plant.getBrokenHealth() && changedImageCount == 1) {
            changedImageCount++;
            Platform.runLater(() -> {
                plantImageView.setImage(plant.getBrokenImage());
            });

        } else if (plant.getHealth() <= plant.getCrackedHealth() && changedImageCount == 0) {
            changedImageCount++;
            Platform.runLater(() -> {
                plantImageView.setImage(plant.getCrackedImage());
            });
        }
    }
}
