package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.FumeShroomController;
import Model.Plant.SunProducer.SunShroom;
import javafx.scene.image.Image;

public class FumeShroom extends Attacker {

    private final Image attackImage;
    private final Image sleepImage;

    public FumeShroom(double posX, int row, double posY, int column) {
        super(false, 75, 300,
                ImageController.getImage("/plant/fume-shroom/FumeShroom.gif"),
                ImageController.getImage("/bullet/Fume Shroom/bullet.gif"),
                ImageController.getImage("/map/common/blank.png"),
                20, 1.4, 4, 4, posX, row, posY, column);

        this.attackImage =
                ImageController.getImage("/plant/fume-shroom/FumeShroomAttack.gif");

        this.sleepImage =
                ImageController.getImage("/plant/fume-shroom/FumeShroomSleep.gif");

        addPlantToController();
    }

    public Image getAttackImage() {
        return attackImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }

    @Override
    protected void addPlantToController() {
        controller = new FumeShroomController(this);
    }
}
