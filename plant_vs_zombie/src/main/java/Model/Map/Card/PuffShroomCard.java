package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.PeashooterController;
import Controller.Plant.Attacker.PuffShroomController;
import Model.Plant.Attacker.PuffShroom;
import Model.Plant.Plant;

public class PuffShroomCard extends PlantCard {

    private static PuffShroomCard instance;

    public static PuffShroomCard getPuffShroomCard() {
        if (instance == null) {
            instance = new PuffShroomCard();
        }
        return instance;
    }

    private PuffShroomCard() {
        super(ImageController.getImage("/map/card/normal/puff-shroom.png"),
                ImageController.getImage("/map/card/selected/puff-shroom.png"),
                ImageController.getImage("/map/card/waiting/puff-shroom2.png"),
                ImageController.getImage("/map/plant/normal/puf-shroom.gif"),
                ImageController.getImage("/map/plant/transparent/puf-shroom.png"),
                0, "PuffShroom");
    }

    @Override
    public Plant getPlant(double posX, int row) {
        return new PuffShroom(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        PuffShroomController.getPuffShroomController().addPuffShroom((PuffShroom) plant);
    }
}
