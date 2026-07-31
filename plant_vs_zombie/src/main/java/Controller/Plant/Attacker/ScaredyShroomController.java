package Controller.Plant.Attacker;

import Controller.Plant.PlantController;
import Model.Map.Card.ScaredyShroomCard;
import Model.Plant.Attacker.ScaredyShroom;
import Model.Zombie.Zombie;
import javafx.animation.Interpolator;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Comparator;

public class ScaredyShroomController extends PlantController {

    private final ScaredyShroom plant;
    private ArrayList<Zombie> zombies;
    private boolean isCrying = false;

    public ScaredyShroomController(ScaredyShroom plant) {
        super(plant);
        this.plant = plant;
    }

    @Override
    public void activePlant() {
        setImagView();

        if (gameController.getCurrentLevel().
                getChapterNumber() == 1){
            plantImageView.setImage(plant.getSleepImage());
            return;
        }

        getZombies();
        checkZombies();
        checkCrying();
    }

    private void getZombies() {
        zombies = gameController.getCurrentZombies(plant.getRow());
    }

    private void checkCrying() {
        new Thread(() -> {
            while (gameController.isGameRunning() && !plant.isPlantDead()) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                if (zombies.isEmpty())
                    continue;

                if (zombies.getFirst().getXPosition() <=
                        plant.getPosX() + plant.getCryingRange() * 121 - 50) {
                    isCrying = true;
                    if (plantImageView.getImage() != plant.getCryingImage())
                        plantImageView.setImage(plant.getCryingImage());
                } else {
                    isCrying = false;
                    if (plantImageView.getImage() != plant.getPalntImage())
                        plantImageView.setImage(plant.getPalntImage());
                }
            }
        }).start();
    }

    private void checkZombies() {
        new Thread(() -> {
            while (gameController.isGameRunning() && !plant.isPlantDead()) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                if (zombies.isEmpty() || isCrying)
                    continue;

//                zombies.sort(Comparator.comparing(Zombie::getXPosition));

                for (int i = 0; i < zombies.size(); i++) {
                    if (zombies.getFirst().getXPosition() >
                            plant.getRange() * 121 + plant.getPosX())
                        break;
                    if (zombies.get(i).getPredictedHealth() > 0) {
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

    private void shoot(Zombie zombie) {
        ImageView pea = new ImageView(plant.getPeaImage());
        pea.setFitWidth(35);
        pea.setFitHeight(35);
        pea.setPreserveRatio(true);

        Platform.runLater(() -> {
            gameController.
                    getAnchorPane().getChildren().add(pea);

            TranslateTransition transition =
                    new TranslateTransition(Duration.seconds
                            (Math.abs(zombie.getXPosition() - plant.getPosX()) / 500), pea);

            transition.setFromX(plant.getPosX() + 40);
            transition.setFromY(plant.getPosY() + 50);
            transition.setToX(zombie.getXPosition() + 110);
            transition.setToY(plant.getPosY() + 50);
            transition.setInterpolator(Interpolator.LINEAR);

            transition.setOnFinished(event -> {
                pea.setFitWidth(50);
                pea.setFitHeight(50);
                pea.setImage(plant.getPeaExplosionImage());

                PauseTransition pause = new PauseTransition(Duration.seconds(.10));
                pause.setOnFinished(e2 -> {
                    gameController.getAnchorPane().getChildren().remove(pea);
                    zombie.getController().takeDamage(plant.getDamage());
                });
                pause.play();
            });
            transition.setCycleCount(1);
            transition.play();
            zombie.getController().predictDamage(plant.getDamage());
        });
    }

}
