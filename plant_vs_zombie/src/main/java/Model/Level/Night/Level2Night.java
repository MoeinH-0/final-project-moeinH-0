package Model.Level.Night;

import Model.Level.Level;

import java.util.ArrayList;

public class Level2Night extends Level {

    private static Level2Night instance;

    private Level2Night() {
        super(1,1,1,new ArrayList<>());
    }

    public static Level2Night getLevel2Night() {
        if (instance == null) {
            instance = new Level2Night();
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
