package Model.Plant.Attacker;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class PuffShroom extends Attacker{

    private final Image sleepImage;

    public PuffShroom(double posX, int row) {
        super(false, 0,300,
                ImageController.getImage("/plant/puff-shroom/PuffShroom.gif"),
                ImageController.getImage("/bullet/Shroom/PuffShroom.png"),
                ImageController.getImage("/bullet/Shroom/BulletMushRoomExplode.gif"),
                20, 1.5, 3, 2, posX, row);

        this.sleepImage = ImageController.getImage("/plant/puff-shroom/PuffShroomSleep.gif");
    }

    public Image getSleepImage() {
        return sleepImage;
    }
}
