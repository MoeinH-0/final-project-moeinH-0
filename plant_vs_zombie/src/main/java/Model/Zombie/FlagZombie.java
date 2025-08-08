package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.FlagZombieController;
import Model.Image.Zombie.FlagZombieImages;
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
                FlagZombieImages.getInstance().getFlagZombieImage();

        flagZombieAttackImage =
                FlagZombieImages.getInstance().getFlagZombieAttackImage();

        flagZombieLostHeadImage =
                FlagZombieImages.getInstance().getFlagZombieLostHeadImage();

        flagZombieLostHeadAttackImage =
                FlagZombieImages.getInstance().getFlagZombieLostHeadAttackImage();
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
