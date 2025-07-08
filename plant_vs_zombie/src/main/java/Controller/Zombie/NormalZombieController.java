package Controller.Zombie;

public class NormalZombieController {

    private static NormalZombieController instance;

    private NormalZombieController() {}

    public static NormalZombieController getNormalZombieController() {
        if (instance == null) {
            instance = new NormalZombieController();
        }
        return instance;
    }
}
