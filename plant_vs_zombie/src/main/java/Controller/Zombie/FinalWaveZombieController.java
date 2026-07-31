package Controller.Zombie;

import Model.Zombie.FinalWaveZombie;

public class FinalWaveZombieController {

    private static FinalWaveZombieController instance;

    private FinalWaveZombieController() {}

    public static FinalWaveZombieController getInstance() {
        if (instance == null)
            instance = new FinalWaveZombieController();
        return instance;
    }

    public void addFinalWaveZombie(FinalWaveZombie finalWaveZombie){

    }
}
