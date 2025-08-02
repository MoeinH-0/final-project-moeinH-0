package Controller.Plant;

import Controller.Game.GameController;
import Model.Map.Card.PlantCard;
import Model.Plant.Plant;
import javafx.scene.image.ImageView;

public abstract class PlantController {

    protected boolean isPlantDead;
    protected ImageView plantImageView;
    private final Plant plant;
    protected final GameController gameController;

    protected PlantController(Plant plant) {
        this.plant = plant;
        gameController = GameController.getGameController();
    }


    public abstract void activePlant();

    public void takeDamage(int amount) {
        plant.setHealth(plant.getHealth() - amount);
        if (plant.getHealth() <= 0) {
            removePlant();
            isPlantDead = true;
        }
    }

    protected void removePlant() {
        GameController.getGameController().
                removePlant(plant.getRow(), plant.getColumn());
    }

    protected void setImagView() {
        plantImageView =
                gameController.getPlantImageView
                        (plant.getRow(), plant.getColumn());
    }
}
