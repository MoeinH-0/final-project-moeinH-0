package Model.Image.Zombie;

import Controller.Other.ImageController;
import Controller.Zombie.NewspaperZombieController;
import Model.Zombie.Zombie;
import javafx.scene.image.Image;

public class NewspaperZombieImages{

    private final Image dieImage =
            ImageController.getImage("/zombie/Newspaper Zombie/Die.gif");

    private final Image headImage =
            ImageController.getImage("/zombie/Newspaper Zombie/Head.gif");

    private final Image headAttack0Image =
            ImageController.getImage("/zombie/Newspaper Zombie/HeadAttack0.gif");

    private final Image headAttack1Image =
            ImageController.getImage("/zombie/Newspaper Zombie/HeadAttack1.gif");

    private final Image headWalk0Image =
            ImageController.getImage("/zombie/Newspaper Zombie/HeadWalk0.gif");

    private final Image headWalk1Image =
            ImageController.getImage("/zombie/Newspaper Zombie/HeadWalk1.gif");

    private final Image lostHeadAttackImage =
            ImageController.getImage("/zombie/Newspaper Zombie/LostHeadAttack0.gif");

    private final Image lostHeadWalkImage =
            ImageController.getImage("/zombie/Newspaper Zombie/LostHeadWalk0.gif");

    private final Image lostNewspaperImage =
            ImageController.getImage("/zombie/Newspaper Zombie/LostNewspaper.gif");

    private static NewspaperZombieImages instance;

    private NewspaperZombieImages() {
    }

    public static NewspaperZombieImages getInstance(){
        if (instance == null)
            instance = new NewspaperZombieImages();
        return instance;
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
