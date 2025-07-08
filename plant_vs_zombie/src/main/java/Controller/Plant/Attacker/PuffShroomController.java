package Controller.Plant.Attacker;

public class PuffShroomController {

    private static PuffShroomController instance;

    private PuffShroomController() {}

    public static PuffShroomController getPuffShroomController() {
        if (instance == null) {
            instance = new PuffShroomController();
        }
        return instance;
    }
}
