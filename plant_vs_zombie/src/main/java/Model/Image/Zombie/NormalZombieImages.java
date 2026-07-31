package Model.Image.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.NormalZombieController;
import Model.Zombie.Zombie;
import javafx.scene.image.Image;

public class NormalZombieImages{

    private final Image zombieImage =
            ImageController.getImage("/zombie/normal Zombie/Zombie.gif");

    private final Image zombie2Image =
            ImageController.getImage("/zombie/normal Zombie/Zombie2.gif");

    private final Image attackImage =
            ImageController.getImage("/zombie/normal Zombie/ZombieAttack.gif");

    private final Image dieImage =
            ImageController.getImage("/zombie/normal Zombie/ZombieDie.gif");

    private final Image headImage =
            ImageController.getImage("/zombie/normal Zombie/ZombieHead.gif");

    private final Image lostHeadImage =
            ImageController.getImage("/zombie/normal Zombie/ZombieLostHead.gif");

    private final Image lostHeadAttackImage =
            ImageController.getImage("/zombie/normal Zombie/ZombieLostHeadAttack.gif");

    private static NormalZombieImages instance;

    NormalZombieImages(){}

    public static NormalZombieImages getInstance(){
        if (instance == null) {
            instance = new NormalZombieImages();
        }
        return instance;
    }

    public Image getZombieImage() {
        return zombieImage;
    }

    public Image getZombie2Image() {
        return zombie2Image;
    }

    public Image getAttackImage() {
        return attackImage;
    }

    public Image getDieImage() {
        return dieImage;
    }

    public Image getHeadImage() {
        return headImage;
    }

    public Image getLostHeadImage() {
        return lostHeadImage;
    }

    public Image getLostHeadAttackImage() {
        return lostHeadAttackImage;
    }
}
