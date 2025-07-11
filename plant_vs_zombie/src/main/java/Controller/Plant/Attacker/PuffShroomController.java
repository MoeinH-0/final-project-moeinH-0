package Controller.Plant.Attacker;

import Model.Plant.Attacker.PuffShroom;

public class PuffShroomController {

    private static PuffShroomController instance;

    private PuffShroomController() {}

    public static PuffShroomController getPuffShroomController() {
        if (instance == null) {
            instance = new PuffShroomController();
        }
        return instance;
    }

    public void addPuffShroom(PuffShroom puffShroom) {
    }
}
