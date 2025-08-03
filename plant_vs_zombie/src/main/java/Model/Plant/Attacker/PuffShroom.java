package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.PuffShroomController;
import javafx.scene.image.Image;

public class PuffShroom extends Attacker{

    private final Image sleepImage;

    public PuffShroom(double posX, int row, double posY, int column) {
        super(false, 0,300,
                ImageController.getImage("/plant/puff-shroom/PuffShroom.gif"),
                ImageController.getImage("/bullet/Shroom/PuffShroom.png"),
                ImageController.getImage("/bullet/Shroom/BulletMushRoomExplode.gif"),
                20, 1.5, 2.5, 2, posX, row,posY, column);

        this.sleepImage = ImageController.getImage("/plant/puff-shroom/PuffShroomSleep.gif");

        addPlantToController();
    }

    public Image getSleepImage() {
        return sleepImage;
    }

    @Override
    protected void addPlantToController() {
        controller = new PuffShroomController(this);
    }
}
