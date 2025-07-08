package Controller.Zombie;

public class ScreenDoorZombieController {

    private static ScreenDoorZombieController instance;

    private ScreenDoorZombieController() {}

    public static ScreenDoorZombieController getInstance() {
        if (instance == null) {
            instance = new ScreenDoorZombieController();
        }
        return instance;
    }
}
