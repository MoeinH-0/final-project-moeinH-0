package Controller.Plant.Defensive;

import Model.Plant.Defensive.WallNut;

public class WallNutController {

    private static WallNutController instance;

    private WallNutController() {}

    public static WallNutController getWallNutController() {
        if (instance == null) {
            instance = new WallNutController();
        }
        return instance;
    }

    public void addWallNut(WallNut wallNut) {

    }
}
