package Controller.Zombie;

public class NewspaperZombieController {

    private static NewspaperZombieController instance;

    private NewspaperZombieController() {}

    public static NewspaperZombieController getNewspaperZombieController() {
        if (instance == null) {
            instance = new NewspaperZombieController();
        }
        return instance;
    }
}
