package Model.Level.Night;

import Model.Level.Level;

public class Level2Night extends Level {

    private static Level2Night instance;

    private Level2Night() {}

    public static Level2Night getLevel2Night() {
        if (instance == null) {
            instance = new Level2Night();
        }
        return instance;
    }
}
