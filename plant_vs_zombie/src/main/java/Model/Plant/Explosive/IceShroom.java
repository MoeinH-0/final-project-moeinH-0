package Model.Plant.Explosive;

import Controller.Other.ImageController;
import Controller.Plant.Explosive.IceShroomController;
import Model.Image.Plant.IceShroomImages;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class IceShroom extends Plant {

    private final int explosionRadius;
    private final Image frozenImage;
    private final Image sleepImage;

    public IceShroom(double posX, int row, double posY, int column) {
        super(false,75,
                IceShroomImages.getInstance().getPlantImage(),
                1000,posX, row, posY, column);

        explosionRadius = 20;
        frozenImage = IceShroomImages.getInstance().getFrozenImage();
        sleepImage = IceShroomImages.getInstance().getSleepImage();

        addPlantToController();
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

    @Override
    protected void addPlantToController() {
        controller = new IceShroomController(this);
    }
}
