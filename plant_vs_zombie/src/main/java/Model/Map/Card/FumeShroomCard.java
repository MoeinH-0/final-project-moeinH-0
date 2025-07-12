package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.FumeShroomController;
import Model.Plant.Attacker.Attacker;
import Model.Plant.Attacker.FumeShroom;
import Model.Plant.Plant;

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
    public Attacker getPlant(double posX, int row) {
        return new FumeShroom(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        FumeShroomController.getFumeShroomController().addFumeShroom((FumeShroom) plant);
    }
}
