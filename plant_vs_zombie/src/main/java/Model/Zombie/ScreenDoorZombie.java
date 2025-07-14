package Model.Zombie;


import Controller.Other.ImageController;
import Controller.Zombie.NormalZombieController;
import Controller.Zombie.ScreenDoorZombieController;
import javafx.scene.image.Image;

public class ScreenDoorZombie extends NormalZombie {

    private final Image screenDoorZombieImage;
    private final Image screenDoorZombieAttackImage;
    private final Image screenDoorZombieLostHeadImage;
    private final Image screenDoorZombieLostHeadAttackImage;
    private int doorHealth;

    private ScreenDoorZombie(int row , double spawnTime) {
        super(400, row, spawnTime);
        doorHealth = 700;
        addZombieToController();

        screenDoorZombieImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombie.gif");

        screenDoorZombieAttackImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombieAttack.gif");

        screenDoorZombieLostHeadImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombieLostHeadWalk1.gif");

        screenDoorZombieLostHeadAttackImage =
                ImageController.getImage("/zombie/Screen Door Zombie/ScreenDoorZombieLostHeadAttack1.gif");
    }

    @Override
    void addZombieToController() {
        controller = new ScreenDoorZombieController(this);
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

    public int getDoorHealth() {
        return doorHealth;
    }

    public void setDoorHealth(int doorHealth) {
        this.doorHealth = doorHealth;
    }
}
