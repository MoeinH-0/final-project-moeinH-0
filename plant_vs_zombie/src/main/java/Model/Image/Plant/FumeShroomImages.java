package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.FumeShroomController;
import Model.Plant.Attacker.Attacker;
import javafx.scene.image.Image;

public class FumeShroomImages {

    private static FumeShroomImages instance;

    private FumeShroomImages(){}

    public static FumeShroomImages getInstance(){
        if (instance == null) {
            instance = new FumeShroomImages();
        }
        return instance;
    }

    private final Image plantImage =
            ImageController.getImage("/plant/fume-shroom/FumeShroom.gif");

    private final Image peaImage =
            ImageController.getImage("/bullet/Fume Shroom/bullet.gif");

    private final Image peaExplosionImage =
            ImageController.getImage("/map/common/blank.png");

    private final Image attackImage =
            ImageController.getImage("/plant/fume-shroom/FumeShroomAttack.gif");
    private final Image sleepImage =
            ImageController.getImage("/plant/fume-shroom/FumeShroomSleep.gif");


    public Image getPlantImage() {
        return plantImage;
    }

    public Image getPeaImage() {
        return peaImage;
    }

    public Image getPeaExplosionImage() {
        return peaExplosionImage;
    }

    public Image getAttackImage() {
        return attackImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }
}
