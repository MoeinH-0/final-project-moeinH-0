package Model.Level.Day;

import Model.Level.Level;
import Model.Zombie.ConeHeadZombie;
import Model.Zombie.FlagZombie;
import Model.Zombie.NormalZombie;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.Random;

public class Level1Day extends Level {

    private static Level1Day instance;

    private Level1Day() {
        super(1, 1,60,
                new ArrayList<>());
    }

    public static Level1Day getLevel1Day() {
        if (instance == null) {
            instance = new Level1Day();
        }
        return instance;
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
    protected void initFinalWaveZombies() {
    }

    @Override
    protected void initWaveSpawnTimes() {
        waveSpawnTimes.add(56.0);
    }

    @Override
    protected void initZombies() {
        zombies = new ArrayList<>();
        Random random = new Random();
//        zombies.add(new NormalZombie(random.nextInt(5),15));
//        zombies.add(new NormalZombie(random.nextInt(5),23));
//        zombies.add(new NormalZombie(random.nextInt(5),35));
//        zombies.add(new NormalZombie(2,42.5));
//        zombies.add(new NormalZombie(4,43));
//        zombies.add(new NormalZombie(random.nextInt(5),58));
//        zombies.add(new FlagZombie(3,62));
//        zombies.add(new NormalZombie(3,63));
//        zombies.add(new NormalZombie(4,66));
//        zombies.add(new NormalZombie(0,66));
//        zombies.add(new NormalZombie(1,66));

        zombies.add(new ConeHeadZombie(0, 0));
        zombies.add(new ConeHeadZombie(1, 0));
        zombies.add(new FlagZombie(2, 0));
        zombies.add(new FlagZombie(3, 0));
        zombies.add(new NormalZombie(4, 0));
    }
}
