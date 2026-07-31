package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.PuffShroomController;
import Model.Plant.Attacker.Attacker;
import javafx.scene.image.Image;

public class PuffShroomImages {

    private final Image plantImage =
            ImageController.getImage("/plant/puff-shroom/PuffShroom.gif");

    private final Image peaImage =
            ImageController.getImage("/bullet/Shroom/PuffShroom.png");

    private final Image peaExplosionImage =
            ImageController.getImage("/bullet/Shroom/BulletMushRoomExplode.gif");

    private final Image sleepImage =
            ImageController.getImage("/plant/puff-shroom/PuffShroomSleep.gif");

    private static PuffShroomImages instance;

    private PuffShroomImages() {}

    public static PuffShroomImages getInstance() {
        if (instance == null) {
            instance = new PuffShroomImages();
        }
        return instance;
    }

    public Image getPlantImage() {
        return plantImage;
    }

    public Image getPeaImage() {
        return peaImage;
    }

    public Image getPeaExplosionImage() {
        return peaExplosionImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }
}
