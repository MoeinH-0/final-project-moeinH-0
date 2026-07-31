package Model.Plant.SunProducer;

import Controller.Other.ImageController;
import Controller.Plant.SunProducer.SunflowerController;
import Model.Image.Plant.SunflowerImages;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class Sunflower extends SunProducer {


    public Sunflower(double posX, int row, double posY, int column) {
        super(true, 50,
                SunflowerImages.getInstance().getPlantImage(),
                300, 24, 50, posX, row, posY, column);

        addPlantToController();
    }

    @Override
    protected void addPlantToController() {
        controller = new SunflowerController(this);
    }
}
