package Model.Image.Plant;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class PeashooterImages {

    private final Image plantImage =
            ImageController.getImage("/plant/peashooter/Peashooter.gif");
    private final Image peaImage =
            ImageController.getImage("/bullet/Pea/pea.png");

    private final Image peaExplosionImage =
            ImageController.getImage("/bullet/Pea/PeaNormalExplode.png");

    private static PeashooterImages instance;

    private PeashooterImages() {
    }

    public static PeashooterImages getInstance() {
        if (instance == null) {
            instance = new PeashooterImages();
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
