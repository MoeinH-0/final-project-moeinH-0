package Controller.Zombie;

import Model.Zombie.NormalZombie;

public class NormalZombieController {

    private static NormalZombieController instance;

    private NormalZombieController() {}

    public static NormalZombieController getNormalZombieController() {
        if (instance == null) {
            instance = new NormalZombieController();
        }
        return instance;
    }

    public synchronized void addNormalZombie(NormalZombie normalZombie) {
    }
}
