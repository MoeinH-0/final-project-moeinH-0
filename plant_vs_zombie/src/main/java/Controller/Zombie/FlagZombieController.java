package Controller.Zombie;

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
}
