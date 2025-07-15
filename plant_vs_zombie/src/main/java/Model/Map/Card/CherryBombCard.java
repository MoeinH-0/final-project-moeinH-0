package Model.Map.Card;

import Controller.Other.ImageController;
import Model.Plant.*;
import Model.Plant.Explosive.CherryBomb;

public class CherryBombCard extends PlantCard {

    private static CherryBombCard instance;

    public static CherryBombCard getCherryBombCard() {
        if (instance == null) {
            instance = new CherryBombCard();
        }
        return instance;
    }

    private CherryBombCard() {
        super(ImageController.getImage("/map/card/normal/cherry bomb.png"),
                ImageController.getImage("/map/card/selected/cherry bomb.png"),
                ImageController.getImage("/map/card/waiting/cherry bomb2.png"),
                ImageController.getImage("/map/plant/normal/cherry-bomb.gif"),
                ImageController.getImage("/map/plant/transparent/cherry bomb.png"),
                150,"CherryBomb");
    }

    @Override
    public Plant getPlant(double posX, double posY, int row, int column) {
        return new CherryBomb(posX, row, posY, column);
    }
}
