package Model.Map.Card;

import Controller.Other.ImageController;
import Model.Plant.Attacker.SnowPea;
import Model.Plant.Plant;

public class SnowPeaCard extends PlantCard {

    private static SnowPeaCard instance;

    public static SnowPeaCard getSnowPeaCard() {
        if (instance == null) {
            instance = new SnowPeaCard();
        }
        return instance;
    }

    private SnowPeaCard() {
        super(ImageController.getImage("/map/card/normal/snow pea.png"),
                ImageController.getImage("/map/card/selected/snow pea.png"),
                ImageController.getImage("/map/card/waiting/snow pea2.png"),
                ImageController.getImage("/map/plant/normal/SnowPea.gif"),
                ImageController.getImage("/map/plant/transparent/SnowPea.png"),
                175, "SnowPea");
    }

    @Override
    public Plant getPlant(double posX, double posY, int row, int column) {
        return new SnowPea(posX, row, posY, column);
    }

}
