package Controller.Plant.SunProducer;

public class SunShroomController {

    private static SunShroomController instance;

    private SunShroomController() {}

    private static SunShroomController getSunShroomController() {
        if (instance == null) {
            instance = new SunShroomController();
        }
        return instance;
    }
}
