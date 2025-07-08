package Model.Level.Fog;

import Model.Level.Level;

public class Level1Fog extends Level {

    private static Level1Fog instance;

    private Level1Fog() {}

    public static Level1Fog getLevel1Fog() {
        if (instance == null) {
            instance = new Level1Fog();
        }
        return instance;
    }
}
