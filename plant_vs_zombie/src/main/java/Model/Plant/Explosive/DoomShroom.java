package Model.Plant.Explosive;

import Controller.Other.ImageController;
import Controller.Plant.Explosive.DoomShroomController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class DoomShroom extends Plant {

    private final int craterRecoveryTime;
    private final int doomExplosionWidth;
    private final int doomExplosionHeight;
    private final Image sleepImage;
    private final Image craterImag;
    private final Image fadedCraterImage;



    public DoomShroom(double posX, int row, double posY, int column) {
        super(false, 125,
                ImageController.getImage("/plant/doom-shroom/DoomShroom.gif"),
                1000, posX, row, posY, column);

        craterRecoveryTime = 180;
        doomExplosionWidth = 7;
        doomExplosionHeight = 5;

        sleepImage = ImageController.getImage("/plant/doom-shroom/Sleep.gif");
        craterImag = ImageController.getImage("/plant/doom-shroom/crater.png");
        fadedCraterImage = ImageController.getImage("/plant/doom-shroom/crater_fading.png");

        addPlantToController();
    }

    public int getCraterRecoveryTime() {
        return craterRecoveryTime;
    }

    public int getDoomExplosionWidth() {
        return doomExplosionWidth;
    }

    public int getDoomExplosionHeight() {
        return doomExplosionHeight;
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
