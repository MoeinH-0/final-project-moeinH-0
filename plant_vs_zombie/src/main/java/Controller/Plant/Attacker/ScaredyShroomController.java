package Controller.Plant.Attacker;

import Model.Plant.Attacker.ScaredyShroom;

public class ScaredyShroomController {

    private static ScaredyShroomController instance;

    private ScaredyShroomController() {}

    public static ScaredyShroomController getScaredyShroomController() {
        if (instance == null) {
            instance = new ScaredyShroomController();
        }
        return instance;
    }

    public void addScaredyShroom(ScaredyShroom scaredyShroom) {
    }
}
