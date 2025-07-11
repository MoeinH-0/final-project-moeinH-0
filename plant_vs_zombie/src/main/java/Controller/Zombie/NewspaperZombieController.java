package Controller.Zombie;

import Model.Zombie.NewspaperZombie;

public class NewspaperZombieController {

    private static NewspaperZombieController instance;

    private NewspaperZombieController() {}

    public static NewspaperZombieController getNewspaperZombieController() {
        if (instance == null) {
            instance = new NewspaperZombieController();
        }
        return instance;
    }

    public synchronized void addNewspaperZombie(NewspaperZombie newspaperZombie) {
    }
}
