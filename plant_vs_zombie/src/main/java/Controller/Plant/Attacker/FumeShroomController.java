package Controller.Plant.Attacker;

import Controller.Game.GameController;
import Controller.Plant.PlantController;
import Model.Map.Card.FumeShroomCard;
import Model.Plant.Attacker.FumeShroom;
import Model.Plant.Attacker.Peashooter;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.ArrayList;

public class FumeShroomController extends PlantController {

    private final FumeShroom plant;
    private ArrayList<Zombie> zombies;

    public FumeShroomController(FumeShroom plant) {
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
    }

    private void getZombies() {
        zombies = gameController.getCurrentZombies(plant.getRow());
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

                ArrayList<Zombie> zombie = new ArrayList<>();

                for (Zombie value : zombies) {
                    if (value.getXPosition() >
                            plant.getPosX() + 320)
                        break;

                    if (value.getPredictedHealth() > 0)
                        zombie.add(value);
                }

                if (!zombie.isEmpty())
                    shoot(zombie);

                try {
                    Thread.sleep(3500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }).start();
    }

    private void shoot(ArrayList<Zombie> zombies1) {
        Platform.runLater(() -> {
            plantImageView.setImage(plant.getAttackImage());
            ImageView pea = new ImageView(plant.getPeaImage());
            pea.setFitWidth(450);
            pea.setFitHeight(50);
            pea.setLayoutX(plant.getPosX() + 98);
            pea.setLayoutY(plant.getPosY() + 20);

            gameController.getAnchorPane().getChildren().add(pea);

            Timeline timeline = new Timeline(
                    new KeyFrame(Duration.millis(2000), e -> {
                        for (Zombie zombie : zombies1)
                            zombie.getController().takeDamage(plant.getDamage());
                        plantImageView.setImage(plant.getPalntImage());
                        gameController.getAnchorPane().getChildren().remove(pea);
                    }));
            timeline.setCycleCount(1);
            timeline.play();
        });
    }
}
