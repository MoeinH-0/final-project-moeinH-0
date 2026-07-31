package Model.Plant;

import Controller.Plant.PlantController;
import javafx.scene.image.Image;

public abstract class Plant {

    private final boolean isUsableInDay;
    private final int sunCost;
    private final Image palntImage;
    private int health;
    private final double posX;
    private final int row;
    private final double posY;
    private final int column;
    protected PlantController controller;
    private boolean isPlantDead = false;

    public Plant(boolean isUsableInDay, int sunCost, Image palntImage,
                 int health, double posX, int row,double posY,int column) {
        this.isUsableInDay = isUsableInDay;
        this.sunCost = sunCost;
        this.palntImage = palntImage;
        this.health = health;
        this.posX = posX;
        this.row = row;
        this.posY = posY;
        this.column = column;
    }

    protected abstract void addPlantToController();

    public boolean isUsableInDay() {
        return isUsableInDay;
    }

    public int getSunCost() {
        return sunCost;
    }

    public Image getPalntImage() {
        return palntImage;
    }

    public PlantController getController() {
        return controller;
    }

    public double getPosX() {
        return posX;
    }

    public int getRow() {
        return row;
    }

    public double getPosY() {
        return posY;
    }

    public int getColumn() {
        return column;
    }

    public synchronized int getHealth() {
        return health;
    }

    public synchronized void setHealth(int health) {
        this.health = health;
    }

    public boolean isPlantDead() {
        return isPlantDead;
    }

    public void setPlantDead() {
        isPlantDead = true;
    }
}
