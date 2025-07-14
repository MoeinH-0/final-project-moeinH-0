package Controller.Zombie;

import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;

public abstract class ZombieController {

    protected final Zombie zombie;
    protected ArrayList<Plant> plants;
    protected AnchorPane anchorPane;
    protected final ImageView zombieImageView;

    public ZombieController(Zombie zombie) {
        this.zombie = zombie;
        zombieImageView = new ImageView();
    }

    public abstract void activeZombie();

    public void burnZombie(){

    }

    public void freezeZombie() {

    }

    public void freezeZombieWithIceShroom() {

    }

    protected abstract void setPlantsInRow();

    protected abstract void setAnchorPane();
}
