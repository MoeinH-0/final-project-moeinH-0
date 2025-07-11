package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.ConeHeadZombieController;
import javafx.scene.image.Image;

public class ConeHeadZombie extends NormalZombie{

    private int coneHealth;

    private final Image coneHeadZombieImage;
    private final Image coneHeadZombieAttackImage;

    public ConeHeadZombie(int row, double spawnTime) {

        super(row, spawnTime);
        coneHealth = 170;

        coneHeadZombieImage =
                ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombie.gif");

        coneHeadZombieAttackImage =
                ImageController.getImage("/zombie/Conehead Zombie/ConeheadZombieAttack.gif");
    }

    @Override
    public void loadZombie() {
        ConeHeadZombieController.getInstance().addConeHeadZombie(this);
    }

    public int getConeHealth() {
        return coneHealth;
    }

    public Image getConeHeadZombieImage() {
        return coneHeadZombieImage;
    }

    public Image getConeHeadZombieAttackImage() {
        return coneHeadZombieAttackImage;
    }

    public void setConeHealth(int coneHealth) {
        this.coneHealth = coneHealth;
    }
}
