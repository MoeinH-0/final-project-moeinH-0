package Controller.Plant.Attacker;

import Controller.Game.GameController;
import Controller.Plant.PlantController;
import Model.Level.Day.Level1Day;
import Model.Plant.Attacker.SnowPea;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import Model.Plant.Attacker.Peashooter;
import Model.Zombie.Zombie;
import javafx.animation.Interpolator;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Comparator;

public class SnowPeaController extends PlantController {

    private final SnowPea plant;
    private ArrayList<Zombie> zombies;

    public SnowPeaController(SnowPea plant) {
        super(plant);
        this.plant = plant;
    }


    @Override
    public void activePlant() {
        setImagView();
        getZombies();
        checkZombies();
    }

    private void getZombies(){
        zombies = gameController.
                getCurrentZombies(plant.getRow());
    }

    private void shoot(Zombie zombie) {
        Platform.runLater(() -> {
            ImageView snowBall = new ImageView(plant.getPeaImage());
            snowBall.setFitWidth(65);
            snowBall.setFitHeight(65);
            snowBall.setPreserveRatio(true);

            gameController.getAnchorPane().getChildren().add(snowBall);

            TranslateTransition transition =
                    new TranslateTransition(Duration.seconds
                            (Math.abs(zombie.getXPosition() - plant.getPosX()) / 700), snowBall);

            transition.setFromX(plant.getPosX() + 73);
            transition.setFromY(plant.getPosY() + 7);
            transition.setToX(zombie.getXPosition() + 80);
            transition.setToY(plant.getPosY() + 7);
            transition.setInterpolator(Interpolator.LINEAR);

            transition.setOnFinished(event -> {
                gameController.getAnchorPane().getChildren().remove(snowBall);
                zombie.getController().takeDamage(plant.getDamage());
                zombie.getController().freezeZombie(500);
            });
            transition.setCycleCount(1);
            transition.play();
            zombie.getController().predictDamage(plant.getDamage());
        });
    }

    private void checkZombies() {
        new Thread(() -> {
            while (gameController.isGameRunning() && !plant.isPlantDead()) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                if (zombies.isEmpty())
                    continue;

//                zombies.sort(Comparator.comparing(Zombie::getXPosition));

                for (int i = 0; i < zombies.size(); i++) {
                    if (zombies.getFirst().getXPosition() >
                            plant.getRange() * 121 + plant.getPosX())
                        break;
                    if (zombies.get(i).getPredictedHealth() > 0){
                        shoot(zombies.get(i));
                        break;
                    }
                }

                try {
                    Thread.sleep((long) (plant.getFireRate() * 1000 - 300));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }).start();
    }
}
