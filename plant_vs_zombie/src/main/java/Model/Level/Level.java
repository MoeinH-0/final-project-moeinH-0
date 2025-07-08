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
    protected final ArrayList<FinalWaveZombie> finalWaveZombies;
    protected final ArrayList<Zombie> zombies;
    protected final ArrayList<Double> zombieSpawnTimes;
    protected final ArrayList<PlantCard> openedPlantCards;

    protected Level(int chapterNumber, int levelNumber,
                    double finalWaveSpawnTime, ArrayList<PlantCard> openedPlantCards) {
        this.chapterNumber = chapterNumber;
        this.levelNumber = levelNumber;
        this.finalWaveSpawnTime = finalWaveSpawnTime;
        this.waveSpawnTimes = new ArrayList<>();
        this.finalWaveZombies = new ArrayList<>();
        this.zombies = new ArrayList<>();
        this.zombieSpawnTimes = new ArrayList<>();
        this.openedPlantCards = openedPlantCards;
        initMapInfo();
        initMapImageView();
        initFinalWaveZombies();
        initWaveSpawnTimes();
        initZombiesWithSpawnTimes();
    }

    protected abstract void initMapInfo();

    protected abstract void initMapImageView();

    protected abstract void initFinalWaveZombies();

    protected abstract void initWaveSpawnTimes();

    protected abstract void initZombiesWithSpawnTimes();

    public String[][] getMapInfo() {
        initMapInfo();
        return mapInfo;
    }

    public ImageView[][] getMapImageView() {
        initMapImageView();
        return mapImageView;
    }

    public int getChapterNumber() {
        return chapterNumber;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public ArrayList<Zombie> getZombies() {
        initZombiesWithSpawnTimes();
        return zombies;
    }

    public ArrayList<Double> getZombieSpawnTimes() {
        return zombieSpawnTimes;
    }

    public double getFinalWaveSpawnTime() {
        return finalWaveSpawnTime;
    }

    public ArrayList<Double> getWaveSpawnTimes() {
        return waveSpawnTimes;
    }

    public ArrayList<FinalWaveZombie> getFinalWaveZombies() {
        initFinalWaveZombies();
        return finalWaveZombies;
    }

    public ArrayList<PlantCard> getOpenedPlantCards() {
        return openedPlantCards;
    }
}
