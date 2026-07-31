package Model.Plant.SunProducer;

import Controller.Other.ImageController;
import Controller.Plant.SunProducer.SunShroomController;
import Model.Image.Plant.SunShroomImages;
import javafx.scene.image.Image;

public class SunShroom extends SunProducer{

    private final int sunAmountAfterGrow;
    private final int growTime;
    private final Image growImage;
    private final Image sleepImage;

    public SunShroom(double posX, int row, double posY, int column) {
        super(false, 25,
                SunShroomImages.getInstance().getPlantImage(),
                300, 3, 25, posX, row, posY, column);

        sunAmountAfterGrow = 50;
        growTime = 4;
        growImage = SunShroomImages.getInstance().getGrowImage();
        sleepImage = SunShroomImages.getInstance().getSleepImage();

        addPlantToController();
    }

    public int getSunAmountAfterGrow() {
        return sunAmountAfterGrow;
    }

    public int getGrowTime() {
        return growTime;
    }

    public Image getGrowImage() {
        return growImage;
    }

    public Image getSleepImage() {
        return sleepImage;
    }

    @Override
    protected void addPlantToController() {
        controller = new SunShroomController(this);
    }
}
