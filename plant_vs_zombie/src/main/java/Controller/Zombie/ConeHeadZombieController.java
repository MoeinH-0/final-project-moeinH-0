package Controller.Zombie;

public class ConeHeadZombieController {

    private static ConeHeadZombieController instance;

    private ConeHeadZombieController() {}

    public static ConeHeadZombieController getInstance() {
        if (instance == null) {
            instance = new ConeHeadZombieController();
        }
        return instance;
    }

}
