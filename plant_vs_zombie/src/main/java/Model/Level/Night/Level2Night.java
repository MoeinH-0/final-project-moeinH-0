package Model.Level.Night;

import Model.Level.Level;
import Model.Zombie.ConeHeadZombie;
import Model.Zombie.FlagZombie;
import Model.Zombie.NormalZombie;
import Model.Zombie.ScreenDoorZombie;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class Level2Night extends Level {

    private static Level2Night instance;

    public static Level2Night getLevel2Night() {
        if (instance == null) {
            instance = new Level2Night();
        }
        return instance;
    }

    private Level2Night() {
        super(2, 2, 92.0);
    }

    @Override
    protected void initMapInfo() {
        this.mapInfo = new String[5][9];
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 9; j++)
                mapInfo[i][j] = "empty";
    }

    @Override
    protected void initMapImageView() {
        this.mapImageView = new ImageView[5][9];
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 9; j++)
                mapImageView[i][j] = new ImageView();
    }


    @Override
    protected void initWaveSpawnTimes() {
        waveSpawnTimes.add(84.0);
    }

    @Override
    protected void initZombies() {
        zombies = new ArrayList<>();
        zombies.add(new NormalZombie(3, 20));
        zombies.add(new NormalZombie(4, 23));
        zombies.add(new ScreenDoorZombie(0, 30));
        zombies.add(new NormalZombie(2, 44.5));
        zombies.add(new NormalZombie(3, 44));
        zombies.add(new NormalZombie(4, 56));
        zombies.add(new NormalZombie(4, 60));
        zombies.add(new ConeHeadZombie(2, 60));
        zombies.add(new NormalZombie(4, 61));
        zombies.add(new NormalZombie(1, 70));
        zombies.add(new ConeHeadZombie(3, 70));
        zombies.add(new ConeHeadZombie(4, 70));
        zombies.add(new FlagZombie(3, 95));
        zombies.add(new ScreenDoorZombie(0, 98));
        zombies.add(new ConeHeadZombie(1, 98));
        zombies.add(new NormalZombie(1, 99));
        zombies.add(new ConeHeadZombie(2, 99));
        zombies.add(new ScreenDoorZombie(2, 100));
        zombies.add(new ConeHeadZombie(3, 101));
        zombies.add(new NormalZombie(0, 105));
        zombies.add(new ScreenDoorZombie(1, 105));
        zombies.add(new NormalZombie(2, 105));
        zombies.add(new ConeHeadZombie(3, 105));
        zombies.add(new NormalZombie(4, 105));
    }
}
