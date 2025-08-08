package Model.Image.Plant;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class WallNutImages {

    private final Image plantImage =
            ImageController.getImage("/plant/wall-nut/walnut_full_life.gif");

    private final Image crackedImage =
            ImageController.getImage("/plant/wall-nut/Wallnut_cracked1.gif");
    private final Image brokenImage =
            ImageController.getImage("/plant/wall-nut/Wallnut_cracked2.gif");


    private static WallNutImages instance;

    private WallNutImages() {
    }

    public static WallNutImages getInstance() {
        if (instance == null) {
            instance = new WallNutImages();
        }
        return instance;
    }

    public Image getPlantImage() {
        return plantImage;
    }

    public Image getCrackedImage() {
        return crackedImage;
    }

    public Image getBrokenImage() {
        return brokenImage;
    }

}
