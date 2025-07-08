package Controller.Plant.Attacker;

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
}
