package Model.Level.Fog;

import Model.Level.Level;

import java.util.ArrayList;

public class Level1Fog extends Level {

    private static Level1Fog instance;

    private Level1Fog() {
        super(1,11,1,new ArrayList<>());
    }

    public static Level1Fog getLevel1Fog() {
        if (instance == null) {
            instance = new Level1Fog();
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
