package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.ScaredyShroomController;
import Model.Plant.Attacker.ScaredyShroom;
import Model.Plant.Plant;

public class ScaredyShroomCard extends PlantCard {

    private static ScaredyShroomCard instance;

    public static ScaredyShroomCard getScaredyShroomCard() {
        if (instance == null) {
            instance = new ScaredyShroomCard();
        }
        return instance;
    }

    private ScaredyShroomCard() {
        super(ImageController.getImage("/map/card/normal/scaredy-shroom.png"),
                ImageController.getImage("/map/card/selected/scaredy-shroom.png"),
                ImageController.getImage("/map/card/waiting/scaredy-shroom2.png"),
                ImageController.getImage("/map/plant/normal/scary-shroom.gif"),
                ImageController.getImage("/map/plant/transparent/scary-shroom.png"),
                25, "ScaredyShroom");
    }

    @Override
    public Plant getPlant(double posX, int row) {
        return new ScaredyShroom(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        ScaredyShroomController.getScaredyShroomController().addScaredyShroom((ScaredyShroom) plant);
    }
}
