package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.RepeaterController;
import Model.Plant.Attacker.Attacker;
import javafx.scene.image.Image;

public class RepeaterImages {

    private final Image plantImage =
            ImageController.getImage("/plant/repeater/repeater.gif");

    private final Image peaImage =
            ImageController.getImage("/bullet/Pea/pea.png");

    private final Image peaExplosionImage =
            ImageController.getImage("/bullet/Pea/PeaNormalExplode.png");

    private static RepeaterImages instance;

    private RepeaterImages() {}

    public static RepeaterImages getInstance() {
        if (instance == null) {
            instance = new RepeaterImages();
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
