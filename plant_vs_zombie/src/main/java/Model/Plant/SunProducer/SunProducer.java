package Model.Plant.SunProducer;

import Controller.Other.ImageController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public abstract class SunProducer extends Plant {

    private final int sunGenerateTime;
    private final int sunGenerateAmount;

    private final Image sunImage;


    public SunProducer(boolean isUsableInDay, int sunCost, Image palntImage,
                       int health, int sunGenerateTime, int sunGenerateAmount,
                       double posX, int row,double posY,int column) {

        super(isUsableInDay, sunCost, palntImage, health, posX, row, posY, column);

        this.sunGenerateTime = sunGenerateTime;
        this.sunGenerateAmount = sunGenerateAmount;

        sunImage = ImageController.getImage("/map/common/Sun.gif");
    }



    public int getSunGenerateTime() {
        return sunGenerateTime;
    }

    public int getSunGenerateAmount() {
        return sunGenerateAmount;
    }

    public Image getSunImage() {
        return sunImage;
    }
}
