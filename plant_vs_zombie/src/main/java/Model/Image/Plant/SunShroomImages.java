package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.SunProducer.SunShroomController;
import Model.Plant.SunProducer.SunProducer;
import javafx.scene.image.Image;

public class SunShroomImages {

    private final Image plantImage =
            ImageController.getImage("/plant/sun-shroom/SunShroom2.gif");

    private final Image growImage =
            ImageController.getImage("/plant/sun-shroom/SunShroom.gif");

    private final Image sleepImage =
            ImageController.getImage("/plant/sun-shroom/SunShroomSleep.gif");


    private static SunShroomImages instance;

    private SunShroomImages() {}

    public static SunShroomImages getInstance() {
        if (instance == null) {
            instance = new SunShroomImages();
        }
        return instance;
    }

    public Image getPlantImage() {
        return plantImage;
    }

    public Image getGrowImage() {
        return growImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }

}
