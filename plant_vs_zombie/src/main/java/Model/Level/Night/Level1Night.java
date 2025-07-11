package Model.Level.Night;

import Model.Level.Level;

import java.util.ArrayList;

public class Level1Night extends Level {

    private static Level1Night instance;

    private Level1Night() {
        super(1,1,1,
        new ArrayList<>());
    }

    public static Level1Night getLevel1Night() {
        if (instance == null) {
            instance = new Level1Night();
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
