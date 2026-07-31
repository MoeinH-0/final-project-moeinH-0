package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.NormalZombieController;
import Model.Image.Zombie.NormalZombieImages;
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
                NormalZombieImages.getInstance().getZombieImage();

        zombie2Image =
                NormalZombieImages.getInstance().getZombie2Image();

        attackImage =
                NormalZombieImages.getInstance().getAttackImage();

        dieImage =
                NormalZombieImages.getInstance().getDieImage();

        headImage =
                NormalZombieImages.getInstance().getHeadImage();

        lostHeadImage =
                NormalZombieImages.getInstance().getLostHeadImage();

        lostHeadAttackImage =
                NormalZombieImages.getInstance().getLostHeadAttackImage();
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
