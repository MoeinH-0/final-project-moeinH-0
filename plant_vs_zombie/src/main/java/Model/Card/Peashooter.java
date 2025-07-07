package Model.Card;

import Controller.Other.ImageController;
import Model.Plant.Attacker.Attacker;

;

public class Peashooter extends Attacker {

    public Peashooter() {
        super(true, 100, 300,
                ImageController.getImage("/plant/peashooter/Peashooter.gif"),
                ImageController.getImage("/bullet/Pea/pea.png"),
                ImageController.getImage("/bullet/Pea/PeaNormalExplode.png"),
                20, 1.4, 9, 2.8);
    }

}
