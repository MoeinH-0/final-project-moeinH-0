package Model.Level.Night;

import Model.Level.Level;

public class Level1Night extends Level {

    private static Level1Night instance;

    private Level1Night() {}

    private static Level1Night getLevel1Night() {
        if (instance == null) {
            instance = new Level1Night();
        }
        return instance;
    }
}
