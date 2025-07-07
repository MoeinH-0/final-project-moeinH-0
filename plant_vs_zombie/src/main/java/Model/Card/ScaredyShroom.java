package Model.Card;

import Controller.Other.ImageController;
import Model.Plant.Attacker.Attacker;
import javafx.scene.image.Image;

public class ScaredyShroom extends Attacker {

    private final Image cryingImage;
    private final double cryingRange;
    private final Image sleepImage;


    public ScaredyShroom() {
        super(false, 25, 300,
                ImageController.getImage("/plant/scaredy-shroom/ScaredyShroom.gif"),
                ImageController.getImage("/bullet/Shroom/PuffShroom.png"),
                ImageController.getImage("/bullet/Shroom/BulletMushRoomExplode.gif"),
                20, 1.5, 6,2.8);

        this.cryingImage = ImageController.getImage("/plant/scaredy-shroom/ScaredyShroomCry.gif");
        this.cryingRange = 1;
        this.sleepImage = ImageController.getImage("/plant/scaredy-shroom/ScaredyShroomSleep.gif");
    }

    public Image getCryingImage() {
        return cryingImage;
    }

    public double getCryingRange() {
        return cryingRange;
    }

    public Image getSleepImage() {
        return sleepImage;
    }
}
