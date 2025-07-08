package Model.Plant.Attacker;

import Model.Plant.Plant;

import java.awt.*;
import javafx.scene.image.Image;


public abstract class Attacker extends Plant {

    private final Image peaImage;
    private final Image peaExplosionImage;
    private final int damage;
    private final double fireRate;
    private final double range;
    private final double peaSpeed;

    public Attacker(boolean isUsableInDay, int sunCost,int health,
                    Image plantImage, Image peaImage,Image peaExplosionImage, int damage,
                    double fireRate, double range, double peaSpeed,double posX, int row) {

        super(isUsableInDay, sunCost, plantImage,health, posX, row);

        this.peaImage = peaImage;
        this.peaExplosionImage = peaExplosionImage;
        this.damage = damage;
        this.fireRate = fireRate;
        this.range = range;
        this.peaSpeed = peaSpeed;
    }

    public Image getPeaImage() {
        return peaImage;
    }

    public Image getPeaExplosionImage() {
        return peaExplosionImage;
    }

    public int getDamage() {
        return damage;
    }

    public double getFireRate() {
        return fireRate;
    }

    public double getRange() {
        return range;
    }

    public double getPeaSpeed() {
        return peaSpeed;
    }

}
