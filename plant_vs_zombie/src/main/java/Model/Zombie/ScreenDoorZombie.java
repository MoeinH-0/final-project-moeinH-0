package Model.Zombie;


import Controller.Other.ImageController;
import javafx.scene.image.Image;

import java.awt.*;

public class ScreenDoorZombie extends NormalZombie {

    private final Image screenDoorZombieImage;
    private final Image screenDoorZombieAttackImage;
    private final Image screenDoorZombieLostHeadImage;
    private final Image screenDoorZombieLostHeadAttackImage;
    private int doorHealth;

    private ScreenDoorZombie(int row) {
        super(400, row);
        doorHealth = 700;

        screenDoorZombieImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombie.gif");

        screenDoorZombieAttackImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombieAttack.gif");

        screenDoorZombieLostHeadImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombieLostHeadWalk1.gif");

        screenDoorZombieLostHeadAttackImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombieLostHeadAttack1.gif");
    }

    @Override
    public void attack(Zombie zombie) {
    }

    public Image getScreenDoorZombieImage() {
        return screenDoorZombieImage;
    }

    public Image getScreenDoorZombieAttackImage() {
        return screenDoorZombieAttackImage;
    }

    public Image getScreenDoorZombieLostHeadImage() {
        return screenDoorZombieLostHeadImage;
    }

    public Image getScreenDoorZombieLostHeadAttackImage() {
        return screenDoorZombieLostHeadAttackImage;
    }

    public int getDoorHealth() {
        return doorHealth;
    }

    public void setDoorHealth(int doorHealth) {
        this.doorHealth = doorHealth;
    }
}
