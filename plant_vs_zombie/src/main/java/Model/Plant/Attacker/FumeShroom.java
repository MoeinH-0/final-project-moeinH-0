package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.FumeShroomController;
import Model.Image.Plant.FumeShroomImages;
import Model.Plant.SunProducer.SunShroom;
import javafx.scene.image.Image;

public class FumeShroom extends Attacker {

    private final Image attackImage;
    private final Image sleepImage;

    public FumeShroom(double posX, int row, double posY, int column) {
        super(false, 75, 300,
                FumeShroomImages.getInstance().getPlantImage(),
                FumeShroomImages.getInstance().getPeaImage(),
                FumeShroomImages.getInstance().getPeaExplosionImage(),
                20, 1.4, 4, 4, posX, row, posY, column);

        this.attackImage =
                FumeShroomImages.getInstance().getAttackImage();

        this.sleepImage =
                FumeShroomImages.getInstance().getSleepImage();;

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
