package Model.Level.Pool;

import Model.Level.Level;

import java.util.ArrayList;

public class Level1Pool extends Level {

    private static Level1Pool instance;

    private Level1Pool() {
        super(1,1,1,new ArrayList<>());
    }

    public static Level1Pool getLevel1Pool() {
        if (instance == null) {
            instance = new Level1Pool();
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
