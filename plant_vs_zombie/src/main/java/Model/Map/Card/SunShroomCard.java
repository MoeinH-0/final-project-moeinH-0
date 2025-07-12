package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.SunProducer.SunShroomController;
import Model.Plant.Plant;
import Model.Plant.SunProducer.SunShroom;

public class SunShroomCard extends PlantCard {

    private static SunShroomCard instance;

    public static SunShroomCard getSunShroomCard() {
        if (instance == null) {
            instance = new SunShroomCard();
        }
        return instance;
    }

    private SunShroomCard() {
        super(ImageController.getImage("/map/card/normal/sun-shroom.png"),
                ImageController.getImage("/map/card/selected/sun-shroom.png"),
                ImageController.getImage("/map/card/waiting/sun-shroom2.png"),
                ImageController.getImage("/map/plant/normal/sun-shroom.gif"),
                ImageController.getImage("/map/plant/transparent/sun-shroom.png"),
                25,"SunShroom");
    }

    @Override
    public Plant getPlant(double posX, int row) {
        return new SunShroom(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        SunShroomController.getSunShroomController().addSunShroom((SunShroom) plant);
    }
}
