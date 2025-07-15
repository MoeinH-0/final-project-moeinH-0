package Model.Map.Card;

import Controller.Other.ImageController;
import Model.Plant.Explosive.IceShroom;
import Model.Plant.Plant;

public class IceShroomCard extends PlantCard {

    private static IceShroomCard instance;

    public static IceShroomCard getIceShroomCard() {
        if (instance == null) {
            instance = new IceShroomCard();
        }
        return instance;
    }

    private IceShroomCard() {
        super(ImageController.getImage("/map/card/normal/ice-shroom.png"),
                ImageController.getImage("/map/card/selected/ice-shroom.png"),
                ImageController.getImage("/map/card/waiting/ice-shroom2.png"),
                ImageController.getImage("/map/plant/normal/ice-shroom.gif"),
                ImageController.getImage("/map/plant/transparent/ice-shroom.png"),
                75,"IceShroom");
    }

    @Override
    public Plant getPlant(double posX, double posY, int row, int column) {
        return new IceShroom(posX, row, posY, column);
    }

}
