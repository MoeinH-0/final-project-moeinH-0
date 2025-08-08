package Model.Image.Plant;

import Controller.Other.ImageController;
import Controller.Plant.Explosive.IceShroomController;
import Model.Plant.Explosive.IceShroom;
import Model.Plant.Plant;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;

public class IceShroomImages{

    private static IceShroomImages instance;

    private IceShroomImages(){}

    public static IceShroomImages getInstance(){
        if(instance == null){
            instance = new IceShroomImages();
        }
        return instance;
    }

    private final Image plantImage =
            ImageController.getImage("/plant/ice-shroom/IceShroom.gif");
    private final Image frozenImage =
            ImageController.getImage("/plant/ice-shroom/Snow.gif");
    private final Image sleepImage =
            ImageController.getImage("/plant/ice-shroom/iceShroomSleep.gif");


    public Image getPlantImage() {
        return plantImage;
    }

    public Image getFrozenImage() {
        return frozenImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }

}
