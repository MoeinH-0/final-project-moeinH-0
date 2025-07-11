package Controller.Zombie;

import Model.Zombie.FlagZombie;

public class FlagZombieController {

    private static FlagZombieController instance;

    private FlagZombieController() {
    }

    public static FlagZombieController getFlagZombieController() {
        if (instance == null) {
            instance = new FlagZombieController();
        }
        return instance;
    }

    public synchronized void addFlagZombie(FlagZombie flagZombie) {
    }
}
