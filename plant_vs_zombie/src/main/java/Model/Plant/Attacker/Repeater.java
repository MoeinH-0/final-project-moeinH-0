package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.RepeaterController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class Repeater extends Attacker {

    private final double secondaryShotDelay;

    public Repeater(double posX, int row, double posY, int column) {
        super(true, 200, 300,
                ImageController.getImage("/plant/repeater/repeater.gif"),
                ImageController.getImage("/bullet/Pea/pea.png"),
                ImageController.getImage("/bullet/Pea/PeaNormalExplode.png"),
                20, 1.4, 9, 2.8, posX, row, posY, column);

        secondaryShotDelay = 0.1;

        addPlantToController();
    }

    public double getSecondaryShotDelay() {
        return secondaryShotDelay;
    }

    @Override
    protected void addPlantToController() {
        controller = new RepeaterController(this);
    }
}
