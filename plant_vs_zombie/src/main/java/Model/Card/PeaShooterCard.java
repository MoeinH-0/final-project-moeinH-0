package Model.Card;

import Controller.Other.ImageController;
import Model.Plant.*;

public class PeaShooterCard extends Card {

    public PeaShooterCard() {
        super(ImageController.getImage("/map/card/normal/peashooter.png"),
                ImageController.getImage("/map/card/selected/peashooter.png"),
                ImageController.getImage("/map/card/waiting/peashooter2.png"),
                ImageController.getImage("/map/plant/normal/peashooter.gif"),
                ImageController.getImage("/map/plant/transparent/peashooter.png"));
    }

    @Override
    public Plant getPlant() {
        return new Peashooter();
    }

    @Override
    public void addPlant(Plant plant) {

    }
}
