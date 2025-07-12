package Model.Map.Card;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.PeashooterController;
import Model.Plant.*;
import Model.Plant.Attacker.Peashooter;

public class PeaShooterCard extends PlantCard {

    private static PeaShooterCard instance;

    public static PeaShooterCard getPeaShooterCard() {
        if (instance == null) {
            instance = new PeaShooterCard();
        }
        return instance;
    }

    private PeaShooterCard() {
        super(ImageController.getImage("/map/card/normal/peashooter.png"),
                ImageController.getImage("/map/card/selected/peashooter.png"),
                ImageController.getImage("/map/card/waiting/peashooter2.png"),
                ImageController.getImage("/map/plant/normal/peashooter.gif"),
                ImageController.getImage("/map/plant/transparent/peashooter.png"),
                100,"PeaShooter");
    }

    @Override
    public Plant getPlant(double posX, int row) {
        return new Peashooter(posX, row);
    }

    @Override
    public void loadPlant(Plant plant) {
        PeashooterController.getPeashooterController().addPeashooter((Peashooter) plant);
    }
}
