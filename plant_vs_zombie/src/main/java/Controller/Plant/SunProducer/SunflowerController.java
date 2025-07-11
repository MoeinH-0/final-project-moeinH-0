package Controller.Plant.SunProducer;

import Model.Plant.SunProducer.Sunflower;

public class SunflowerController {

    private static SunflowerController instance;

    private SunflowerController() {}

    public static SunflowerController getSunflowerController() {
        if (instance == null) {
            instance = new SunflowerController();
        }
        return instance;
    }

    public void addSunflower(Sunflower sunflower) {
    }
}
