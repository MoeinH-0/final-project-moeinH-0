package Model.Level;

import Model.Map.Card.PlantCard;
import Model.Zombie.FinalWaveZombie;
import Model.Zombie.Zombie;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public abstract class Level {

    protected String[][] mapInfo;
    protected ImageView[][] mapImageView;
    protected final int chapterNumber;
    protected final int levelNumber;
    protected final double finalWaveSpawnTime;
    protected final ArrayList<Double> waveSpawnTimes;
    protected ArrayList<Zombie> zombies;

    protected Level(int chapterNumber, int levelNumber, double finalWaveSpawnTime) {
        this.chapterNumber = chapterNumber;
        this.levelNumber = levelNumber;
        this.finalWaveSpawnTime = finalWaveSpawnTime;
        this.waveSpawnTimes = new ArrayList<>();
        this.zombies = new ArrayList<>();
        initWaveSpawnTimes();
    }

    protected abstract void initMapInfo();

    protected abstract void initMapImageView();

    protected abstract void initWaveSpawnTimes();

    protected abstract void initZombies();

    public String[][] getMapInfo() {
        initMapInfo();
        return mapInfo;
    }

    public ImageView[][] getMapImageViews() {
        initMapImageView();
        return mapImageView;
    }

    public int getChapterNumber() {
        return chapterNumber;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public synchronized ArrayList<Zombie> getZombies() {
        initZombies();
        return zombies;
    }

    public synchronized double getFinalWaveSpawnTime() {
        return finalWaveSpawnTime;
    }

    public synchronized ArrayList<Double> getWaveSpawnTimes() {
        return waveSpawnTimes;
    }

}
