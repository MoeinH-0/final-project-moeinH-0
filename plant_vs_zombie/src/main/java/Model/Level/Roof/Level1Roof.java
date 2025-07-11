package Model.Level.Roof;

import Model.Level.Level;

import java.util.ArrayList;

public class Level1Roof extends Level {

    private static Level1Roof instance;

    private Level1Roof() {
        super(1,1,1,new ArrayList<>());
    }

    public static Level1Roof getLevel1Roof() {
        if (instance == null) {
            instance = new Level1Roof();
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
