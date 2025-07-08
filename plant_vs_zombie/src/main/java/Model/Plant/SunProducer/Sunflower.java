package Model.Plant.SunProducer;

import Controller.Other.ImageController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class Sunflower extends SunProducer {

    private final int firstSunGenerateTime;

    public Sunflower(double posX, int row) {
        super(true, 50,
                ImageController.getImage("/plant/sunflower/SunFlower1.gif"),
                300, 24, 25, posX, row);

        firstSunGenerateTime = 15;
    }

    public int getFirstSunGenerateTime() {
        return firstSunGenerateTime;
    }
}
