package Model.Image.Zombie;


import Controller.Other.ImageController;
import Controller.Zombie.ScreenDoorZombieController;
import javafx.scene.image.Image;

public class ScreenDoorZombieImages extends NormalZombieImages {

    private final Image screenDoorZombieImage =
            ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombie.gif");

    private final Image screenDoorZombieAttackImage =
            ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombieAttack.gif");

    private final Image screenDoorZombieLostHeadImage =
            ImageController.getImage("/zombie/Screen Door Zombie/LostHeadWalk1.gif");

    private final Image screenDoorZombieLostHeadAttackImage =
            ImageController.getImage("/zombie/Screen Door Zombie/LostHeadAttack1.gif");

    private static ScreenDoorZombieImages instance;

    private ScreenDoorZombieImages() {
    }

    public static ScreenDoorZombieImages getInstance() {
        if (instance == null) {
            instance = new ScreenDoorZombieImages();
        }
        return instance;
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
}
