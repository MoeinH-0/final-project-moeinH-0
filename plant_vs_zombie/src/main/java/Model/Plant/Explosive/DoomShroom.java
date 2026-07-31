package Model.Plant.Explosive;

import Controller.Other.ImageController;
import Controller.Plant.Explosive.DoomShroomController;
import Model.Image.Plant.DoomShroomImages;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class DoomShroom extends Plant {

    private final int craterRecoveryTime;
    private final double explosionRadius;
    private final Image sleepImage;
    private final Image craterImag;
    private final Image fadedCraterImage;

    public DoomShroom(double posX, int row, double posY, int column) {
        super(false, 125,
                DoomShroomImages.getInstance().getPlantImage(),
                1000, posX, row, posY, column);

        craterRecoveryTime = 180;
        explosionRadius = 3;

        sleepImage = DoomShroomImages.getInstance().getSleepImage();
        craterImag = DoomShroomImages.getInstance().getCraterImag();
        fadedCraterImage = DoomShroomImages.getInstance().getFadedCraterImage() ;

        addPlantToController();
    }

    public int getCraterRecoveryTime() {
        return craterRecoveryTime;
    }

    public double getExplosionRadius() {
        return explosionRadius;
    }

    public Image getSleepImage() {
        return sleepImage;
    }

    public Image getCraterImag() {
        return craterImag;
    }

    public Image getFadedCraterImage() {
        return fadedCraterImage;
    }

    @Override
    protected void addPlantToController() {
        controller = new DoomShroomController(this);
    }
}
