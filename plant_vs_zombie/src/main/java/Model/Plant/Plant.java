package Model.Plant;

import java.awt.*;
import javafx.scene.image.Image;
import Controller.Other.ImageController;

public abstract class Plant {

    private final boolean isUsableInDay;
    private final int sunCost;
    private final Image palntImage;
    private int health;

    public Plant(boolean isUsableInDay, int sunCost, Image palntImage,int health) {
        this.isUsableInDay = isUsableInDay;
        this.sunCost = sunCost;
        this.palntImage = palntImage;
        this.health = health;
    }

    public boolean isUsableInDay() {
        return isUsableInDay;
    }

    public int getSunCost() {
        return sunCost;
    }

    public Image getPalntImage() {
        return palntImage;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}
