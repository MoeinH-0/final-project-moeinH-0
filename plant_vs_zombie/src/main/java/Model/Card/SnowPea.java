package Model.Card;

import Controller.Other.ImageController;
import Model.Plant.Attacker.Attacker;

public class SnowPea extends Attacker {

    public SnowPea() {
        super(true, 175, 300,
                ImageController.getImage("/plant/snow pea/SnowPea.gif"),
                ImageController.getImage("/bullet/SnowPea/icebullet.gif"),
                ImageController.getImage("/map/common/blank.png"),
                20, 1.4, 9, 2.8);
    }
}
