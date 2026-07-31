package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.Explosive.DoomShroomController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class DoomShroomImages {

    private final Image plantImage =
            ImageController.getImage("/plant/doom-shroom/DoomShroom.gif");

    private final Image sleepImage =
            ImageController.getImage("/plant/doom-shroom/Sleep.gif");

    private final Image craterImag =
            ImageController.getImage("/plant/doom-shroom/crater.png");

    private final Image fadedCraterImage =
            ImageController.getImage("/plant/doom-shroom/crater_fading.png");

    private static DoomShroomImages instance;

    private DoomShroomImages() {
    }

    public static DoomShroomImages getInstance() {
        if (instance == null) {
            instance = new DoomShroomImages();
        }
        return instance;
    }

    public Image getPlantImage() {
        return plantImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }

    public Image getCraterImag() {
        return craterImag;
    }

    public Image getFadedCraterImage() {
        return fadedCraterImage;
    }

}
