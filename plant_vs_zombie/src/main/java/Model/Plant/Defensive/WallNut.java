package Model.Plant.Defensive;

import Controller.Other.ImageController;
import Controller.Plant.Defensive.WallNutController;
import Model.Plant.Plant;
import javafx.scene.image.Image;

public class WallNut extends Plant {

    private final Image crackedImage;
    private final Image brokenImage;
    private final double crackedHealth;
    private final double brokenHealth;

    public WallNut(double posX, int row, double posY, int column) {
        super(true, 50,
                ImageController.getImage("/plant/wall-nut/walnut_full_life.gif"),
                4000, posX, row, posY, column);

        this.crackedImage = ImageController.getImage("/plant/wall-nut/Wallnut_cracked1.gif");
        this.brokenImage = ImageController.getImage("/plant/wall-nut/Wallnut_cracked2.gif");
        this.crackedHealth = 2600;
        this.brokenHealth = 1300;

        addPlantToController();
    }

    public Image getCrackedImage() {
        return crackedImage;
    }

    public Image getBrokenImage() {
        return brokenImage;
    }

    public double getCrackedHealth() {
        return crackedHealth;
    }

    public double getBrokenHealth() {
        return brokenHealth;
    }

    @Override
    protected void addPlantToController() {
        controller = new WallNutController(this);
    }
}
