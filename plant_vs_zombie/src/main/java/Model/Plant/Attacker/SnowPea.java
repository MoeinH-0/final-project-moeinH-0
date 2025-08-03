package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.SnowPeaController;

public class SnowPea extends Attacker{

    public SnowPea(double posX, int row, double posY, int column) {
        super(true, 175, 300,
                ImageController.getImage("/plant/snow pea/SnowPea.gif"),
                ImageController.getImage("/bullet/SnowPea/icebullet.png"),
                ImageController.getImage("/map/common/blank.png"),
                20, 1.4, 9, 2.8, posX, row, posY, column);

        addPlantToController();
    }

    @Override
    protected void addPlantToController() {
        controller = new SnowPeaController(this);
    }
}
