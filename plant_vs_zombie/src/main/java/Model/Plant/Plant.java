package Model.Plant;

import javafx.scene.image.Image;

public abstract class Plant {

    private final boolean isUsableInDay;
    private final int sunCost;
    private final Image palntImage;
    private int health;
    private final double posX;
    private final int row;

    public Plant(boolean isUsableInDay, int sunCost, Image palntImage,
                 int health,double posX,int row) {
        this.isUsableInDay = isUsableInDay;
        this.sunCost = sunCost;
        this.palntImage = palntImage;
        this.health = health;
        this.posX = posX;
        this.row = row;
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

    public double getPosX() {
        return posX;
    }

    public int getRow() {
        return row;
    }

    public synchronized int getHealth() {
        return health;
    }

    public synchronized void setHealth(int health) {
        this.health = health;
    }

}
