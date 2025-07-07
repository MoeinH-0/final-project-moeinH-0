package Model.Card;

import Controller.Other.ImageController;

public class Sunflower extends SunProducer {

    private final int firstSunGenerateTime;

    public Sunflower() {
        super(true, 50,
                ImageController.getImage("/plant/sunflower/SunFlower1.gif"),
                300, 24, 25);

        firstSunGenerateTime = 15;
    }

    public int getFirstSunGenerateTime() {
        return firstSunGenerateTime;
    }
}
