package Controller.Plant.Attacker;

import Model.Plant.Attacker.FumeShroom;

public class FumeShroomController {

    private static FumeShroomController instance;

    private FumeShroomController() {}

    public static FumeShroomController getFumeShroomController() {
        if (instance == null) {
            instance = new FumeShroomController();
        }
        return instance;
    }

    public void addFumeShroom(FumeShroom fumeShroom){

    }
}
