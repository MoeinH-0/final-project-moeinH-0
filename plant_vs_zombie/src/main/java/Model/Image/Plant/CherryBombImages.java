package Model.Image.Plant;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class CherryBombImages{

    private final Image plantImage = ImageController.getImage("/plant/cherry bomb/newCherryBomb.gif");

    private static CherryBombImages instance;

    private CherryBombImages(){}

    public static CherryBombImages getInstance() {
        if (instance == null) {
            instance = new CherryBombImages();
        }
        return instance;
    }

    public Image getPlantImage() {
        return plantImage;
    }
}
