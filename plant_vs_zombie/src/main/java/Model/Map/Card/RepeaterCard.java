package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.RepeaterController;
import Model.Plant.Attacker.Repeater;
import Model.Plant.Plant;

public class RepeaterCard extends PlantCard {

    private static RepeaterCard instance;

    public static RepeaterCard getInstance() {
        if (instance == null) {
            instance = new RepeaterCard();
        }
        return instance;
    }

    private RepeaterCard() {
        super(ImageController.getImage("/map/card/normal/repeater.png"),
                ImageController.getImage("/map/card/selected/repeater.png"),
                ImageController.getImage("/map/card/waiting/repeater2.png"),
                ImageController.getImage("/map/plant/normal/repeater.gif"),
                ImageController.getImage("/map/plant/transparent/repeater.png"),
                200, "Repeater");
    }

    @Override
    public Plant getPlant(double posX, int row) {
        return new Repeater(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        RepeaterController.getRepeaterController().addRepeater((Repeater) plant);
    }
}
