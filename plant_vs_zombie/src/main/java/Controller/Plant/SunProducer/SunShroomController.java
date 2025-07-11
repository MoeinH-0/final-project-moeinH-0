package Controller.Plant.SunProducer;

import Model.Plant.SunProducer.SunShroom;

public class SunShroomController {

    private static SunShroomController instance;

    private SunShroomController() {}

    public static SunShroomController getSunShroomController() {
        if (instance == null) {
            instance = new SunShroomController();
        }
        return instance;
    }

    public void addSunShroom(SunShroom sunShroom) {
    }
}
