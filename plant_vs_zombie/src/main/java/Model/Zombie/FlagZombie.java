package Model.Zombie;

import java.awt.*;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class FlagZombie extends NormalZombie{

    private final Image flagZombieImage;
    private final Image flagZombieAttackImage;
    private final Image flagZombieLostHeadImage;
    private final Image flagZombieLostHeadAttackImage;

    public FlagZombie(int row) {

        super(row);

        flagZombieImage =
                ImageController.getImage("/zombie/Flag Zombie/FlagZombie.gif");

        flagZombieAttackImage =
                ImageController.getImage("/zombie/Flag Zombie/FlagZombieAttack.gif");

        flagZombieLostHeadImage =
                ImageController.getImage("/zombie/Flag Zombie/FlagZombieLostHead.gif");

        flagZombieLostHeadAttackImage =
                ImageController.getImage("/zombie/Flag Zombie/FlagZombieLostHeadAttack.gif");
    }

    @Override
    public void attack(Zombie zombie) {

    }

    public Image getFlagZombieImage() {
        return flagZombieImage;
    }

    public Image getFlagZombieAttackImage() {
        return flagZombieAttackImage;
    }

    public Image getFlagZombieLostHeadImage() {
        return flagZombieLostHeadImage;
    }

    public Image getFlagZombieLostHeadAttackImage() {
        return flagZombieLostHeadAttackImage;
    }
}
