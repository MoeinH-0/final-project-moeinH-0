package Model.Level.Day;

import Model.Level.Level;
import Model.Zombie.ConeHeadZombie;
import Model.Zombie.FlagZombie;
import Model.Zombie.NormalZombie;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class Level3Day extends Level {

    private static Level3Day instance;

    public static Level3Day getLevel3Day() {
        if (instance == null) {
            instance = new Level3Day();
        }
        return instance;
    }

    private Level3Day() {
        super(1, 3, 99.0);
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
        waveSpawnTimes.add(70.0);
        waveSpawnTimes.add(91.0);
    }

    @Override
    protected void initZombies() {
        zombies = new ArrayList<>();
        zombies.add(new NormalZombie(3, 10));
        zombies.add(new NormalZombie(4, 23));
        zombies.add(new NormalZombie(0, 30));
        zombies.add(new NormalZombie(2, 44.5));
        zombies.add(new ConeHeadZombie(3, 45));
        zombies.add(new NormalZombie(1, 53));
        zombies.add(new NormalZombie(4, 56));
        zombies.add(new ConeHeadZombie(4, 60));
        zombies.add(new ConeHeadZombie(2, 60));
        zombies.add(new ConeHeadZombie(4, 61));
        zombies.add(new FlagZombie(2, 77));
        zombies.add(new NormalZombie(0, 77));
        zombies.add(new ConeHeadZombie(1, 77));
        zombies.add(new ConeHeadZombie(2, 77));
        zombies.add(new NormalZombie(3, 77));
        zombies.add(new NormalZombie(4, 77));
        zombies.add(new NormalZombie(4, 78));
        zombies.add(new ConeHeadZombie(1, 84));
        zombies.add(new ConeHeadZombie(2, 84));
        zombies.add(new FlagZombie(2, 99));
        zombies.add(new NormalZombie(2, 100));
        zombies.add(new ConeHeadZombie(1, 100));
        zombies.add(new NormalZombie(1, 101));
        zombies.add(new ConeHeadZombie(2, 101));
        zombies.add(new NormalZombie(2, 102));
        zombies.add(new ConeHeadZombie(3, 103));
    }
}
