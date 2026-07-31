package Model.Map.Card;

import Controller.Other.ImageController;
import Model.Plant.Explosive.DoomShroom;
import Model.Plant.Plant;

public class DoomShroomCard extends PlantCard {

    private static DoomShroomCard instance;

    public static DoomShroomCard getDoomShroomCard() {
        if (instance == null) {
            instance = new DoomShroomCard();
        }
        return instance;
    }

    private DoomShroomCard() {
        super(ImageController.getImage("/map/card/normal/doom-shroom.png"),
                ImageController.getImage("/map/card/selected/doom-shroom.png"),
                ImageController.getImage("/map/card/waiting/doom-shroom2.png"),
                ImageController.getImage("/map/plant/normal/doom-shroom.gif"),
                ImageController.getImage("/map/plant/transparent/doom-shroom.png"),
                125,"DoomShroom");
    }

    @Override
    public Plant getPlant(double posX, double posY, int row, int column) {
        return new DoomShroom(posX, row, posY, column);
    }

}
