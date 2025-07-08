package Controller.Game;

public class Sun {

    private static Sun instance;

    private Sun() {}

    public static Sun getSun() {
        if (instance == null)
            instance = new Sun();
        return instance;
    }
}
