package Model.Level.Roof;

import Model.Level.Level;

public class Level1Roof extends Level {

    private static Level1Roof instance;

    private Level1Roof() {}

    public static Level1Roof getLevel() {
        if (instance == null) {
            instance = new Level1Roof();
        }
        return instance;
    }
}
