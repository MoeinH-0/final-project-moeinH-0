package Model.Plant.Explosive;

import Controller.Other.ImageController;
import Controller.Plant.Explosive.CherryBombController;
import Model.Plant.Plant;

public class CherryBomb extends Plant {

    private final double explosionRadius;

    public CherryBomb(double posX, int row, double posY, int column) {
        super(true, 150,
                ImageController.getImage("/plant/cherry bomb/newCherryBomb.gif"),
                1000,posX, row, posY, column);

        explosionRadius = 1;

        addPlantToController();
    }

    public double getExplosionRadius() {
        return explosionRadius;
    }

    @Override
    protected void addPlantToController() {
        controller = new CherryBombController(this);
    }
}
