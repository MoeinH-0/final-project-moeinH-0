package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.ConeHeadZombieController;
import Controller.Zombie.ScreenDoorZombieController;
import javafx.scene.image.Image;

public class ConeHeadZombie extends NormalZombie {

    private final Image coneHeadZombieImage;
    private final Image coneHeadZombieAttackImage;

    public ConeHeadZombie(int row, double spawnTime) {

        super(370, row, spawnTime);
        addZombieToController();

        coneHeadZombieImage =
                ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombie.gif");

        coneHeadZombieAttackImage =
                ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombieAttack.gif");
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
