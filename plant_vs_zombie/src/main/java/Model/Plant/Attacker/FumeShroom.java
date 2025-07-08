package Model.Plant.Attacker;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class FumeShroom extends Attacker{

    private final Image attackImage;
    private final Image sleepImage;

    public FumeShroom(double posX, int row) {
        super(false, 75, 300,
                ImageController.getImage("/plant/fume-shroom/FumeShroom.gif"),
                ImageController.getImage("/bullet/Fume Shroom/bullet.gif"),
                ImageController.getImage("/map/common/blank.png"),
                20, 1.4, 4, 4, posX, row);

        this.attackImage =
                ImageController.getImage("/plant/fume-shroom/FumeShroomAttack.gif");

        this.sleepImage =
                ImageController.getImage("/plant/fume-shroom/FumeShroomSleep.gif");
    }

    public Image getAttackImage() {
        return attackImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }
}
