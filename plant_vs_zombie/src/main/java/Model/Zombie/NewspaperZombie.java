package Model.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.NewspaperZombieController;
import Model.Image.Zombie.NewspaperZombieImages;
import javafx.scene.image.Image;

public class NewspaperZombie extends Zombie {

    private final double secondSpeed;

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

        super(350, .15, 100, 1.3, row, spawnTime);
        this.secondSpeed = .35;
        addZombieToController();

        dieImage =
                NewspaperZombieImages.getInstance().getDieImage();

        headImage =
                NewspaperZombieImages.getInstance().getHeadImage();

        headAttack0Image =
                NewspaperZombieImages.getInstance().getHeadAttack0Image();

        headAttack1Image =
                NewspaperZombieImages.getInstance().getHeadAttack1Image();

        headWalk0Image =
                NewspaperZombieImages.getInstance().getHeadWalk0Image();

        headWalk1Image =
                NewspaperZombieImages.getInstance().getHeadWalk1Image();

        lostHeadAttackImage =
                NewspaperZombieImages.getInstance().getLostHeadAttackImage();

        lostHeadWalkImage =
                NewspaperZombieImages.getInstance().getLostHeadWalkImage();

        lostNewspaperImage =
                NewspaperZombieImages.getInstance().getLostNewspaperImage();
    }

    @Override
    void addZombieToController() {
        controller = new NewspaperZombieController(this);
    }

    public double getSecondSpeed() {
        return secondSpeed;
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
