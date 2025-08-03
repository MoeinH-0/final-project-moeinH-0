package Model.Map.Card;

import Controller.Other.ImageController;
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
                ImageController.getImage("/map/plant/normal/sun-shroom.png"),
                ImageController.getImage("/map/plant/transparent/sun-shroom.png"),
                25,"SunShroom");
    }

    @Override
    public Plant getPlant(double posX, double posY, int row, int column) {
        return new SunShroom(posX, row, posY, column);
    }


    @Override
    public double getImageOffsetX() {
        return -5;
    }

    @Override
    public double getImageOffsetY() {
        return -15;
    }
}
