package Controller.Game;

public class GameController {

    private static GameController instance;

    private GameController() {}

    public static GameController getGameController() {
        if (instance == null)
            instance = new GameController();
        return instance;
    }
}
