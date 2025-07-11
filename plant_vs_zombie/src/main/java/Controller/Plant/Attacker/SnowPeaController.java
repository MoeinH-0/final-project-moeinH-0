package Controller.Plant.Attacker;

import Model.Plant.Attacker.SnowPea;

public class SnowPeaController {

    private static SnowPeaController instance;

    public static SnowPeaController getSnowPeaController() {
        if (instance == null) {
            instance = new SnowPeaController();
        }
        return instance;
    }

    private SnowPeaController() {
    }

    public void addSnowPea(SnowPea snowPea) {

    }
}
