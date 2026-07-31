package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.SnowPeaController;
import Model.Image.Plant.SnowPeaImages;

public class SnowPea extends Attacker{

    public SnowPea(double posX, int row, double posY, int column) {
        super(true, 175, 300,
                SnowPeaImages.getInstance().getPlantImage(),
                SnowPeaImages.getInstance().getPeaImage(),
                SnowPeaImages.getInstance().getPeaExplosionImage(),
                20, 1.4, 9, 2.8, posX, row, posY, column);

        addPlantToController();
    }

    @Override
    protected void addPlantToController() {
        controller = new SnowPeaController(this);
    }
}
