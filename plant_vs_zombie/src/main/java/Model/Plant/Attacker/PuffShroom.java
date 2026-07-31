package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.PuffShroomController;
import Model.Image.Plant.PuffShroomImages;
import javafx.scene.image.Image;

public class PuffShroom extends Attacker{

    private final Image sleepImage;

    public PuffShroom(double posX, int row, double posY, int column) {
        super(false, 0,300,
                PuffShroomImages.getInstance().getPlantImage(),
                PuffShroomImages.getInstance().getPeaImage(),
                PuffShroomImages.getInstance().getPeaExplosionImage(),
                20, 1.5, 2.5, 2, posX, row,posY, column);

        this.sleepImage = PuffShroomImages.getInstance().getSleepImage();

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
