package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.NormalZombieController;
import javafx.scene.image.Image;

public class NormalZombie extends Zombie {

    private final Image zombieImage;
    private final Image zombie2Image;
    private final Image attackImage;
    private final Image dieImage;
    private final Image headImage;
    private final Image lostHeadImage;
    private final Image lostHeadAttackImage;

    public NormalZombie(int health, int row, double spawnTime) {

        super(health, .15, 100, 1.3, row, spawnTime);
        addZombieToController();

        zombieImage =
                ImageController.getImage("/zombie/normal Zombie/Zombie.gif");

        zombie2Image =
                ImageController.getImage("/zombie/normal Zombie/Zombie2.gif");

        attackImage =
                ImageController.getImage("/zombie/normal Zombie/ZombieAttack.gif");

        dieImage =
                ImageController.getImage("/zombie/normal Zombie/ZombieDie.gif");

        headImage =
                ImageController.getImage("/zombie/normal Zombie/ZombieHead.gif");

        lostHeadImage =
                ImageController.getImage("/zombie/normal Zombie/ZombieLostHead.gif");

        lostHeadAttackImage =
                ImageController.getImage("/zombie/normal Zombie/ZombieLostHeadAttack.gif");
    }

    public NormalZombie(int row, double spawnTime) {
        this(200, row, spawnTime);
    }

    @Override
    void addZombieToController() {
        controller = new NormalZombieController(this);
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
