package Controller.Plant.Explosive;

import Model.Plant.Explosive.DoomShroom;

public class DoomShroomController {

    private static DoomShroomController instance;

    private DoomShroomController() {}

    public static DoomShroomController getDoomShroomController() {
        if (instance == null) {
            instance = new DoomShroomController();
        }
        return instance;
    }

    public void addDoomShroom(DoomShroom doomShroom) {
    }
}
