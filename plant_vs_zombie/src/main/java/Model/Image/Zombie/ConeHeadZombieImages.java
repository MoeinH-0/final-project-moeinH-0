package Model.Image.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.ConeHeadZombieController;
import javafx.scene.image.Image;

public class ConeHeadZombieImages extends NormalZombieImages {

    private final Image coneHeadZombieImage =
            ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombie.gif");

    private final Image coneHeadZombieAttackImage =
            ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombieAttack.gif");

    private static ConeHeadZombieImages instance;

    private ConeHeadZombieImages(){}

    public static ConeHeadZombieImages getInstance(){
        if (instance == null) {
            instance = new ConeHeadZombieImages();
        }
        return instance;
    }

    public Image getConeHeadZombieImage() {
        return coneHeadZombieImage;
    }

    public Image getConeHeadZombieAttackImage() {
        return coneHeadZombieAttackImage;
    }

}
