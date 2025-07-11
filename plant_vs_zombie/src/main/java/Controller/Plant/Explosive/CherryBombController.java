package Controller.Plant.Explosive;

import Model.Plant.Explosive.CherryBomb;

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

    public void addCherryBomb(CherryBomb cherryBomb) {
    }
}
