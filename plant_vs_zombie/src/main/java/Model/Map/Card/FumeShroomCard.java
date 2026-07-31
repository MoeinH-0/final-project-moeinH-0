package Model.Map.Card;

import Controller.Other.ImageController;
import Model.Plant.Attacker.Attacker;
import Model.Plant.Attacker.FumeShroom;

public class FumeShroomCard extends PlantCard {

    private static FumeShroomCard instance;

    public static FumeShroomCard getFumeShroomCard() {
        if (instance == null) {
            instance = new FumeShroomCard();
        }
        return instance;
    }

    private FumeShroomCard() {
        super(ImageController.getImage("/map/card/normal/fume-shroom.png"),
                ImageController.getImage("/map/card/selected/fume-shroom.png"),
                ImageController.getImage("/map/card/waiting/fume-shroom2.png"),
                ImageController.getImage("/map/plant/normal/fume-shroom.gif"),
                ImageController.getImage("/map/plant/transparent/fume-shroom.png"),
                75,"FumeShroom");
    }

    @Override
    public Attacker getPlant(double posX, double posY, int row, int column) {
        return new FumeShroom(posX, row, posY, column);
    }

}
