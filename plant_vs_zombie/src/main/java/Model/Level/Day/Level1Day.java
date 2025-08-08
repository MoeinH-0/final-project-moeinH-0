package Model.Level.Day;

import Model.Level.Level;
import Model.Zombie.*;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.Random;

public class Level1Day extends Level {

    private static Level1Day instance;

    public static Level1Day getLevel1Day() {
        if (instance == null) {
            instance = new Level1Day();
        }
        return instance;
    }

    private Level1Day() {
        super(1, 1, 66.0);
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
        waveSpawnTimes.add(58.0);
    }

    @Override
    protected void initZombies() {
        zombies = new ArrayList<>();
        zombies.add(new NormalZombie(3, 1));
//        zombies.add(new NormalZombie(3, 15));
//        zombies.add(new NormalZombie(4, 23));
//        zombies.add(new NormalZombie(0, 35));
//        zombies.add(new NormalZombie(2, 42.5));
//        zombies.add(new NormalZombie(3, 43));
//        zombies.add(new NormalZombie(4, 44));
//        zombies.add(new FlagZombie(3, 69));
//        zombies.add(new NormalZombie(3, 71));
//        zombies.add(new NormalZombie(4, 73));
//        zombies.add(new NormalZombie(0, 73));
//        zombies.add(new NormalZombie(1, 73));

    }
}
