package Model.Zombie;

import java.awt.*;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class ConeHeadZombie extends NormalZombie{

    private int coneHealth;

    private final Image coneHeadZombieImage;
    private final Image coneHeadZombieAttackImage;

    public ConeHeadZombie(int row) {

        super(row);
        coneHealth = 170;

        coneHeadZombieImage =
                ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombie.gif");

        coneHeadZombieAttackImage =
                ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombieAttack.gif");
    }

    @Override
    public void attack(Zombie zombie) {

    }

    public int getConeHealth() {
        return coneHealth;
    }

    public Image getConeHeadZombieImage() {
        return coneHeadZombieImage;
    }

    public Image getConeHeadZombieAttackImage() {
        return coneHeadZombieAttackImage;
    }

    public void setConeHealth(int coneHealth) {
        this.coneHealth = coneHealth;
    }
}
