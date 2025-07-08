package Model.Level.Pool;

import Model.Level.Level;

public class Level1Pool extends Level {

    private static Level1Pool instance;

    private Level1Pool() {}

    public static Level1Pool getLevel1Pool() {
        if (instance == null) {
            instance = new Level1Pool();
        }
        return instance;
    }
}
