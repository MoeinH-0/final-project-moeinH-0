package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.SunProducer.SunflowerController;
import Model.Plant.Plant;
import Model.Plant.SunProducer.Sunflower;

public class SunflowerCard extends PlantCard {

    private static SunflowerCard instance;

    public static SunflowerCard getSunflowerCard() {
        if (instance == null) {
            instance = new SunflowerCard();
        }
        return instance;
    }

    private SunflowerCard() {
        super(ImageController.getImage("/map/card/normal/sunflower.png"),
                ImageController.getImage("/map/card/selected/sunflower.png"),
                ImageController.getImage("/map/card/waiting/sunflower2.png"),
                ImageController.getImage("/map/plant/normal/sunflower.gif"),
                ImageController.getImage("/map/plant/transparent/sunflower.png"),
                25, "Sunflower");
    }

    @Override
    public Plant getPlant(double posX, int row) {
        return new Sunflower(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        SunflowerController.getSunflowerController().addSunflower((Sunflower) plant);
    }
}
