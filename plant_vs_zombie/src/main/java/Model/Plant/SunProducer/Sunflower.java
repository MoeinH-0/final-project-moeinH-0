package Model.Plant.SunProducer;

import Controller.Other.ImageController;
import Controller.Plant.SunProducer.SunflowerController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class Sunflower extends SunProducer {

    private final int firstSunGenerateTime;

    public Sunflower(double posX, int row, double posY, int column) {
        super(true, 50,
                ImageController.getImage("/plant/sunflower/SunFlower1.gif"),
                300, 24, 50, posX, row, posY, column);

        firstSunGenerateTime = 15;
    }

    public int getFirstSunGenerateTime() {
        return firstSunGenerateTime;
    }

    @Override
    protected void addPlantToController() {
        controller = new SunflowerController(this);
    }
}
