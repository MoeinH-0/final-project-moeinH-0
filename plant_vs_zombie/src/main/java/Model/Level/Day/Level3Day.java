package Model.Level.Day;

import Model.Level.Level;

import java.util.ArrayList;

public class Level3Day extends Level {

    private static Level3Day instance;

    private Level3Day() {
        super(1,1,1,
                new ArrayList<>());
    }

    public static Level3Day getLevel3Day() {
        if (instance == null) {
            instance = new Level3Day();
        }
        return instance;
    }

    @Override
    protected void initMapInfo() {

    }

    @Override
    protected void initMapImageView() {

    }

    @Override
    protected void initFinalWaveZombies() {

    }

    @Override
    protected void initWaveSpawnTimes() {

    }

    @Override
    protected void initZombies() {

    }
}
