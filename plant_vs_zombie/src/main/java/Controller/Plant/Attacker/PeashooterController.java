package Controller.Plant.Attacker;

import Controller.Game.GameController;
import Controller.Plant.PlantController;
import Model.Plant.Attacker.Peashooter;
import Model.Zombie.Zombie;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Comparator;

public class PeashooterController extends PlantController {

    private final Peashooter plant;
    private ArrayList<Zombie> zombies;

    public PeashooterController(Peashooter plant) {
        super(plant);
        this.plant = plant;
    }


    @Override
    public void activePlant() {
        getZombies();
        checkZombies();

    }

    private void getZombies() {
        zombies = GameController.
                getGameController().
                getCurrentZombies(plant.getRow());
    }

    private void shoot(Zombie zombie) {
        Platform.runLater(() -> {
            ImageView pea = new ImageView(plant.getPeaImage());
            TranslateTransition transition =
                    new TranslateTransition(Duration.seconds
                            ((zombie.getXPosition()- plant.getPosX() - 73)/(plant.getPeaSpeed() * 121)),pea);

            transition.setFromX(plant.getPosX() + 73);
            transition.setFromY(pla);
            transition.setToX(0);
            transition.setToY();

            transition.setOnFinished(event -> {});

            transition.play();
        });
    }

    private void checkZombies() {
        new Thread(() -> {
            while (GameController.getGameController().
                    isGameRunning() && !isPlantDead) {

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                if (zombies.isEmpty())
                    continue;

                zombies.sort(Comparator.comparing(Zombie::getXPosition).reversed());
                if (zombies.getFirst().getXPosition() < plant.getRange() * 121)
                    shoot(zombies.getFirst());

                try {
                    Thread.sleep((long)( plant.getFireRate() * 1000 - 1000));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }
}
