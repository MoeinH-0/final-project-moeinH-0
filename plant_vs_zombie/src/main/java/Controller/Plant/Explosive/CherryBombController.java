package Controller.Plant.Explosive;

import Controller.Plant.PlantController;
import Model.Plant.Attacker.Peashooter;
import Model.Plant.Explosive.CherryBomb;
import Model.Zombie.Zombie;

import java.util.ArrayList;

public class CherryBombController extends PlantController {

    private final CherryBomb plant;
    private ArrayList<ArrayList<Zombie>> zombies;

    public CherryBombController(CherryBomb plant) {
        super(plant);
        this.plant = plant;
    }

    @Override
    public void activePlant() {
        setImagView();
        getZombies();
        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            for (int i = 0; i < zombies.size(); i++)
                for (int j = 0; j < zombies.get(i).size(); j++) {
                    Zombie zombie = zombies.get(i).get(j);
                    if (Math.abs(zombie.getRow() - plant.getRow()) <=
                            plant.getExplosionRadius() &&
                            Math.abs(plant.getPosX() - zombie.getXPosition()) + 80 <=
                    plant.getExplosionRadius() * 121)
                        zombie.getController().burnZombie();
                }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            removePlant();
        }).start();
    }

    private void getZombies() {
        zombies = new ArrayList<>();
        zombies.add(gameController.getCurrentZombies(0));
        zombies.add(gameController.getCurrentZombies(1));
        zombies.add(gameController.getCurrentZombies(2));
        zombies.add(gameController.getCurrentZombies(3));
        zombies.add(gameController.getCurrentZombies(4));
    }

}
