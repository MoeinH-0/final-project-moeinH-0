package Model.Plant.Attacker;

import java.awt.*;

import Controller.Other.ImageController;
;

public class Peashooter extends Attacker {

    public Peashooter(double posX, int row) {
        super(true, 100, 300,
                ImageController.getImage("/plant/peashooter/Peashooter.gif"),
                ImageController.getImage("/bullet/Pea/pea.png"),
                ImageController.getImage("/bullet/Pea/PeaNormalExplode.png"),
                20, 1.4, 9, 2.8, posX, row);
    }

}
