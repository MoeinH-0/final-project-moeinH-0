package Controller.Zombie;

import Model.Zombie.ScreenDoorZombie;

public class ScreenDoorZombieController {

    private static ScreenDoorZombieController instance;

    private ScreenDoorZombieController() {}

    public static ScreenDoorZombieController getInstance() {
        if (instance == null) {
            instance = new ScreenDoorZombieController();
        }
        return instance;
    }

    public synchronized void addScreenDoorZombie(ScreenDoorZombie screenDoorZombie) {
    }
}
