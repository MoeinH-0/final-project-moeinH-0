package Controller.Plant.Attacker;

public class SnowPeaController {

    private static SnowPeaController instance;

    private static SnowPeaController getSnowPeaController() {
        if (instance == null) {
            instance = new SnowPeaController();
        }
        return instance;
    }
}
