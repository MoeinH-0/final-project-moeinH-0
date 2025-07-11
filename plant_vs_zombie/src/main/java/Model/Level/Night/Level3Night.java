package Model.Level.Night;

import Model.Level.Level;

import java.util.ArrayList;

public class Level3Night extends Level {

    private static Level3Night instance;

    private Level3Night() {
        super(1,1,1,new ArrayList<>());
    }

    public static Level3Night getLevel3Night() {
        if (instance == null) {
            instance = new Level3Night();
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
