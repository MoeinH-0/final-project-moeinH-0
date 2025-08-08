package Model.Image.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.FlagZombieController;
import javafx.scene.image.Image;

public class FlagZombieImages extends NormalZombieImages {

    private final Image flagZombieImage =
            ImageController.getImage("/zombie/Flag Zombie/FlagZombie.gif");

    private final Image flagZombieAttackImage =
            ImageController.getImage("/zombie/Flag Zombie/FlagZombieAttack.gif");

    private final Image flagZombieLostHeadImage =
            ImageController.getImage("/zombie/Flag Zombie/FlagZombieLostHead.gif");

    private final Image flagZombieLostHeadAttackImage =
            ImageController.getImage("/zombie/Flag Zombie/FlagZombieLostHeadAttack.gif");

    private static FlagZombieImages instance;

    private FlagZombieImages(){}

    public static FlagZombieImages getInstance(){
        if (instance == null) {
            instance = new FlagZombieImages();
        }
        return instance;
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
