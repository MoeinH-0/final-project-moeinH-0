package Model.Plant.Attacker;

import Controller.Other.ImageController;
import Controller.Plant.Attacker.ScaredyShroomController;
import Model.Image.Plant.ScaredyShroomImages;
import javafx.scene.image.Image;

public class ScaredyShroom extends Attacker{

    private final Image cryingImage;
    private final double cryingRange;
    private final Image sleepImage;


    public ScaredyShroom(double posX, int row, double posY, int column) {
        super(false, 25, 300,
                ScaredyShroomImages.getInstance().getPlantImage(),
                ScaredyShroomImages.getInstance().getPeaImage(),
                ScaredyShroomImages.getInstance().getPeaExplosionImage(),
                20, 1.5, 6,2.8, posX, row,posY, column);

        this.cryingImage = ScaredyShroomImages.getInstance().getCryingImage();
        this.cryingRange = 1;
        this.sleepImage = ScaredyShroomImages.getInstance().getSleepImage();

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
