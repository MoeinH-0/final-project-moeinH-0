package Model.Card;

import Controller.Other.ImageController;
import Model.Plant.Attacker.Repeater;
import Model.Plant.Plant;

public class RepeaterCard extends Card {


    public RepeaterCard() {
        super(ImageController.getImage("/map/card/normal/repeater.png"),
                ImageController.getImage("/map/card/selected/repeater.png"),
                ImageController.getImage("/map/card/waiting/repeater2.png"),
                ImageController.getImage("/map/plant/normal/repeater.gif"),
                ImageController.getImage("/map/plant/transparent/repeater.png"));
    }

    @Override
    public Plant getPlant() {
        return new Repeater();
    }

    @Override
    public void addPlant(Plant plant) {

    }
}
