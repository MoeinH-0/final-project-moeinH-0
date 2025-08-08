package Model.Plant.Attacker;

import java.awt.*;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.PeashooterController;
import Model.Image.Plant.PeashooterImages;
;

public class Peashooter extends Attacker {

    public Peashooter(double posX, int row, double posY, int column) {
        super(true, 100, 300,
                PeashooterImages.getInstance().getPlantImage(),
                PeashooterImages.getInstance().getPeaImage(),
                PeashooterImages.getInstance().getPeaExplosionImage(),
                20, 1.4, 9, 2.8, posX, row, posY, column);

        addPlantToController();
    }

    @Override
    protected void addPlantToController() {
        controller = new PeashooterController(this);
    }
}
