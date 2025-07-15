package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.FlagZombieController;
import javafx.scene.image.Image;

public class FlagZombie extends NormalZombie{

    private final Image flagZombieImage;
    private final Image flagZombieAttackImage;
    private final Image flagZombieLostHeadImage;
    private final Image flagZombieLostHeadAttackImage;

    public FlagZombie(int row, double spawnTime) {

        super(row, spawnTime);
        addZombieToController();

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
    void addZombieToController() {
        controller = new FlagZombieController(this);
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
