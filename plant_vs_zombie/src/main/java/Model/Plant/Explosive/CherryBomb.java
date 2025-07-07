package Model.Plant.Explosive;

import Controller.Other.ImageController;
import Model.Plant.Plant;

public class CherryBomb extends Plant {

    private final double explosionRadius;

    public CherryBomb() {
        super(true, 150,
                ImageController.getImage("/plant/cherry bomb/newCherryBomb.gif"),
                1000);

        explosionRadius = 1;
    }

    public double getExplosionRadius() {
        return explosionRadius;
    }
}
