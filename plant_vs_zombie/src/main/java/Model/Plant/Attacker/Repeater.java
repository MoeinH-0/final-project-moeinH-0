package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.RepeaterController;
import Model.Image.Plant.RepeaterImages;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class Repeater extends Attacker {

    private final double secondaryShotDelay;

    public Repeater(double posX, int row, double posY, int column) {
        super(true, 200, 300,
                RepeaterImages.getInstance().getPlantImage(),
                RepeaterImages.getInstance().getPeaImage(),
                RepeaterImages.getInstance().getPeaExplosionImage(),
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
