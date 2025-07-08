package Model.Level.Day;

import Model.Level.Level;

public class Level3Day extends Level {

    private static Level3Day instance;

    private Level3Day() {}

    private static Level3Day getLevel3Day() {
        if (instance == null) {
            instance = new Level3Day();
        }
        return instance;
    }
}
