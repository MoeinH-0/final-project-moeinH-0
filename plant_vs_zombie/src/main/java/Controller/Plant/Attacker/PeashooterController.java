package Controller.Plant.Attacker;

public class PeashooterController {

    private static PeashooterController instance;

    private PeashooterController() {
    }

    public static PeashooterController getPeashooterController() {
        if (instance == null) {
            instance = new PeashooterController();
        }
        return instance;
    }
}
