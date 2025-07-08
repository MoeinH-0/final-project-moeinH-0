package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class Repeater extends Attacker {

    private final double secondaryShotDelay;

    public Repeater(double posX, int row) {
        super(true, 200, 300,
                ImageController.getImage("/plant/repeater/repeater.gif"),
                ImageController.getImage("/bullet/Pea/pea.png"),
                ImageController.getImage("/bullet/Pea/PeaNormalExplode.png"),
                20, 1.4, 9, 2.8, posX, row);

        secondaryShotDelay = 0.1;
    }

    public double getSecondaryShotDelay() {
        return secondaryShotDelay;
    }
}
