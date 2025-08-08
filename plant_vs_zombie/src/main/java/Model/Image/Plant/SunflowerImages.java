package Model.Image.Plant;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class SunflowerImages {

    private final Image plantImage =
            ImageController.getImage("/plant/sunflower/SunFlower1.gif");

    private static SunflowerImages instance;

    private SunflowerImages() {}

    public static SunflowerImages getInstance() {
        if (instance == null) {
            instance = new SunflowerImages();
        }
        return instance;
    }

    public Image getPlantImage() {
        return plantImage;
    }
}
