package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.ScaredyShroomController;
import Model.Plant.Attacker.Attacker;
import javafx.scene.image.Image;

public class ScaredyShroomImages {

    private static ScaredyShroomImages instance;

    private ScaredyShroomImages() {}

    public static ScaredyShroomImages getInstance() {
        if (instance == null) {
            instance = new ScaredyShroomImages();
        }
        return instance;
    }

    private final Image plantImage =
            ImageController.getImage("/plant/scaredy-shroom/ScaredyShroom.gif");
    private final Image peaImage =
            ImageController.getImage("/bullet/Shroom/PuffShroom.png");

    private final Image peaExplosionImage =
            ImageController.getImage("/bullet/Shroom/BulletMushRoomExplode.gif");

    private final Image cryingImage =
            ImageController.getImage("/plant/scaredy-shroom/ScaredyShroomCry.gif") ;

    private final Image sleepImage =
            ImageController.getImage("/plant/scaredy-shroom/ScaredyShroomSleep.gif");


    public Image getPlantImage() {
        return plantImage;
    }

    public Image getPeaImage() {
        return peaImage;
    }

    public Image getPeaExplosionImage() {
        return peaExplosionImage;
    }

    public Image getCryingImage() {
        return cryingImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }
}
