package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.NewspaperZombieController;
import javafx.scene.image.Image;

public class NewspaperZombie extends Zombie {

    private final double secondSpeed;
    private int newspaperHealth;

    private final Image dieImage;
    private final Image headImage;
    private final Image headAttack0Image;
    private final Image headAttack1Image;
    private final Image headWalk0Image;
    private final Image headWalk1Image;
    private final Image lostHeadAttackImage;
    private final Image lostHeadWalkImage;
    private final Image lostNewspaperImage;

    public NewspaperZombie(int row, double spawnTime) {

        super(180, .2, 100, 1.3, row, spawnTime);
        this.secondSpeed = .5;

        dieImage =
                ImageController.getImage("/zombie/Newspaper Zombie/Die.gif");

        headImage =
                ImageController.getImage("/zombie/Newspaper Zombie/Head.gif");

        headAttack0Image =
                ImageController.getImage("/zombie/Newspaper Zombie/HeadAttack0.gif");

        headAttack1Image =
                ImageController.getImage("/zombie/Newspaper Zombie/HeadAttack1.gif");

        headWalk0Image =
                ImageController.getImage("/zombie/Newspaper Zombie/HeadWalk0.gif");

        headWalk1Image =
                ImageController.getImage("/zombie/Newspaper Zombie/HeadWalk1.gif");

        lostHeadAttackImage =
                ImageController.getImage("/zombie/Newspaper Zombie/LostHeadAttack0.gif");

        lostHeadWalkImage =
                ImageController.getImage("/zombie/Newspaper Zombie/LostHeadWalk0.gif");

        lostNewspaperImage =
                ImageController.getImage("/zombie/Newspaper Zombie/LostNewspaper.gif");
    }

    @Override
    public void loadZombie() {
        NewspaperZombieController.
                getNewspaperZombieController().addNewspaperZombie(this);
    }

    public double getSecondSpeed() {
        return secondSpeed;
    }

    public int getNewspaperHealth() {
        return newspaperHealth;
    }

    public void setNewspaperHealth(int newspaperHealth) {
        this.newspaperHealth = newspaperHealth;
    }

    public Image getDieImage() {
        return dieImage;
    }

    public Image getHeadImage() {
        return headImage;
    }

    public Image getHeadAttack0Image() {
        return headAttack0Image;
    }

    public Image getHeadAttack1Image() {
        return headAttack1Image;
    }

    public Image getHeadWalk0Image() {
        return headWalk0Image;
    }

    public Image getHeadWalk1Image() {
        return headWalk1Image;
    }

    public Image getLostHeadAttackImage() {
        return lostHeadAttackImage;
    }

    public Image getLostHeadWalkImage() {
        return lostHeadWalkImage;
    }

    public Image getLostNewspaperImage() {
        return lostNewspaperImage;
    }
}
