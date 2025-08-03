package Model.Plant.Attacker;

import java.awt.*;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.PeashooterController;
;

public class Peashooter extends Attacker {

    public Peashooter(double posX, int row, double posY, int column) {
        super(true, 100, 300,
                ImageController.getImage("/plant/peashooter/Peashooter.gif"),
                ImageController.getImage("/bullet/Pea/pea.png"),
                ImageController.getImage("/bullet/Pea/PeaNormalExplode.png"),
                20, 1.4, 9, 2.8, posX, row, posY, column);

        addPlantToController();
    }

    @Override
    protected void addPlantToController() {
        controller = new PeashooterController(this);
    }
}
