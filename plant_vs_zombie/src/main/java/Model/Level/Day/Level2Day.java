package Model.Level.Day;

import Model.Level.Level;

import java.util.ArrayList;

public class Level2Day extends Level {

    private static Level2Day instance;

    private Level2Day() {
        super(1,2,1,
                new ArrayList<>());
    }

    public static Level2Day getLevel2Day() {
        if (instance == null) {
            instance = new Level2Day();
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
