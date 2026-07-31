package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.ConeHeadZombieController;
import Controller.Zombie.ScreenDoorZombieController;
import Model.Image.Zombie.ConeHeadZombieImages;
import javafx.scene.image.Image;

public class ConeHeadZombie extends NormalZombie {

    private final Image coneHeadZombieImage;
    private final Image coneHeadZombieAttackImage;

    public ConeHeadZombie(int row, double spawnTime) {

        super(370, row, spawnTime);
        addZombieToController();

        coneHeadZombieImage =
                ConeHeadZombieImages.getInstance().getConeHeadZombieImage();

        coneHeadZombieAttackImage =
                ConeHeadZombieImages.getInstance().getConeHeadZombieAttackImage();
    }

    @Override
    void addZombieToController() {
        controller = new ConeHeadZombieController(this);
    }

    public Image getConeHeadZombieImage() {
        return coneHeadZombieImage;
    }

    public Image getConeHeadZombieAttackImage() {
        return coneHeadZombieAttackImage;
    }

}
