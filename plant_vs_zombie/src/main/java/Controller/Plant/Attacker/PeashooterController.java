package Controller.Plant.Attacker;

import Model.Plant.Attacker.Peashooter;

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

    public void addPeashooter(Peashooter peashooter){

    }
}
