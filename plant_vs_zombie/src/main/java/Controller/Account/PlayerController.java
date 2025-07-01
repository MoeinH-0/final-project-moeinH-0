package Controller.Account;

public class PlayerController {

    private static PlayerController instance;

    private PlayerController() {}

    public static PlayerController getPlayerController() {
        if (instance == null)
            instance = new PlayerController();
        return instance;
    }
}

