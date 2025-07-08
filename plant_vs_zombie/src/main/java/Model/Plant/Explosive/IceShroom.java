package Model.Plant.Explosive;

import Controller.Other.ImageController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class IceShroom extends Plant {

    private final int explosionRadius;
    private final Image frozenImage;
    private final Image sleepImage;

    public IceShroom(double posX, int row) {
        super(false,75,
                ImageController.getImage("/plant/ice-shroom/IceShroom.gif"),
                1000,posX, row);

        explosionRadius = 20;
        frozenImage = ImageController.getImage("/plant/ice-shroom/Snow.gif");
        sleepImage = ImageController.getImage("/plant/ice-shroom/iceShroomSleep.gif");
    }

    public int getExplosionRadius() {
        return explosionRadius;
    }

    public Image getFrozenImage() {
        return frozenImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }
}
