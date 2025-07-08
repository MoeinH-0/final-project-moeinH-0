package Controller.Plant.Explosive;

public class CherryBombController {

    private static CherryBombController instance;

    private CherryBombController() {
    }

    public static CherryBombController getCherryBombController() {
        if (instance == null) {
            instance = new CherryBombController();
        }
        return instance;
    }
}
