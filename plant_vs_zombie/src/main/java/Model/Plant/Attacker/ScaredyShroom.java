package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.ScaredyShroomController;
import javafx.scene.image.Image;

public class ScaredyShroom extends Attacker{

    private final Image cryingImage;
    private final double cryingRange;
    private final Image sleepImage;


    public ScaredyShroom(double posX, int row, double posY, int column) {
        super(false, 25, 300,
                ImageController.getImage("/plant/scaredy-shroom/ScaredyShroom.gif"),
                ImageController.getImage("/bullet/Shroom/PuffShroom.png"),
                ImageController.getImage("/bullet/Shroom/BulletMushRoomExplode.gif"),
                20, 1.5, 6,2.8, posX, row,posY, column);

        this.cryingImage = ImageController.getImage("/plant/scaredy-shroom/ScaredyShroomCry.gif");
        this.cryingRange = 1;
        this.sleepImage = ImageController.getImage("/plant/scaredy-shroom/ScaredyShroomSleep.gif");

        addPlantToController();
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

    @Override
    protected void addPlantToController() {
        controller = new ScaredyShroomController(this);
    }
}
