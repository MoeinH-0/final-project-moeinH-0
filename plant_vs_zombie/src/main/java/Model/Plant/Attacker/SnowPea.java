package Model.Plant.Attacker;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class SnowPea extends Attacker{

    public SnowPea(double posX, int row) {
        super(true, 175, 300,
                ImageController.getImage("/plant/snow pea/SnowPea.gif"),
                ImageController.getImage("/bullet/SnowPea/icebullet.gif"),
                ImageController.getImage("/map/common/blank.png"),
                20, 1.4, 9, 2.8, posX, row);
    }
}
