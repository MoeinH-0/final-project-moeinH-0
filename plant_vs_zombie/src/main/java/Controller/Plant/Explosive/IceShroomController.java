package Controller.Plant.Explosive;

import Model.Plant.Explosive.IceShroom;

public class IceShroomController {
    private static IceShroomController instance;

    private IceShroomController() {
    }

    public static IceShroomController getIceShroomController() {
        if (instance == null) {
            instance = new IceShroomController();
        }
        return instance;
    }

    public void addIceShroom(IceShroom iceShroom) {
    }
}
