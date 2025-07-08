package Model.Level.Day;

import Model.Level.Level;

public class Level2Day extends Level {

    private static Level2Day instance;

    private Level2Day() {}

    public static Level2Day getLevel2Day() {
        if (instance == null) {
            instance = new Level2Day();
        }
        return instance;
    }
}
