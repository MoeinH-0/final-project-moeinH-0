package Controller.Plant.Attacker;

import Model.Plant.Attacker.Repeater;

public class RepeaterController {

    private static RepeaterController instance;

    private RepeaterController() {
    }

    public static RepeaterController getRepeaterController() {
        if (instance == null) {
            instance = new RepeaterController();
        }
        return instance;
    }

    public void addRepeater(Repeater repeater) {
    }
}
