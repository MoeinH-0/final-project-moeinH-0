package Model.Map.Card;

import Controller.Other.ImageController;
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
    public Plant getPlant(double posX, double posY, int row, int column) {
        return new PuffShroom(posX, row, posY, column);
    }

    @Override
    public double getImageOffsetX() {
        return +20;
    }

    @Override
    public double getImageOffsetY() {
        return -20;
    }
}
