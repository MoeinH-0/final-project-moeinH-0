package Model.Level.Night;

import Model.Level.Level;

public class Level3Night extends Level {

    private static Level3Night instance;

    private Level3Night() {
    }

    public static Level3Night getLevel3Night() {
        if (instance == null) {
            instance = new Level3Night();
        }
        return instance;
    }
}
