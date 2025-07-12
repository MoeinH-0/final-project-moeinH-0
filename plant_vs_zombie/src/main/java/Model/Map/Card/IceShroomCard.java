package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.Explosive.IceShroomController;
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
    public Plant getPlant(double posX, int row) {
        return new IceShroom(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        IceShroomController.getIceShroomController().addIceShroom((IceShroom) plant);
    }
}
