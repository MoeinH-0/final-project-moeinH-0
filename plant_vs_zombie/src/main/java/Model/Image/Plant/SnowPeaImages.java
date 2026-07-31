package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.SnowPeaController;
import Model.Plant.Attacker.Attacker;
import javafx.scene.image.Image;

public class SnowPeaImages{

    private final Image plantImage =
            ImageController.getImage("/plant/snow pea/SnowPea.gif");

    private final Image peaImage =
            ImageController.getImage("/bullet/SnowPea/icebullet.png");

    private final Image peaExplosionImage =
            ImageController.getImage("/map/common/blank.png");

    private static SnowPeaImages instance;

    private SnowPeaImages(){}

    public static SnowPeaImages getInstance() {
        if (instance == null) {
            instance = new SnowPeaImages();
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
}
