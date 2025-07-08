package Model.Map.Card;

import Controller.Other.ImageController;
import Model.Plant.Defensive.WallNut;
import Model.Plant.Plant;

public class WallNutCard extends PlantCard {

    private static WallNutCard instance;

    public static WallNutCard getWallNutCard() {
        if (instance == null) {
            instance = new WallNutCard();
        }
        return instance;
    }

    private WallNutCard() {
        super(ImageController.getImage("/map/card/normal/wall-nut.png"),
                ImageController.getImage("/map/card/selected/wall-nut.png"),
                ImageController.getImage("/map/card/waiting/wall-nut2.png"),
                ImageController.getImage("/map/plant/normal/wall-nut.png"),
                ImageController.getImage("/map/plant/transparent/wall-nut.png"));
    }

    @Override
    public Plant getPlant(double posX, int row) {
        return new WallNut(posX, row);
    }

    @Override
    public void addPlant(Plant plant) {

    }
}
