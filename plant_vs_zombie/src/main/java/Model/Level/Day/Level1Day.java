package Model.Level.Day;

import Model.Level.Level;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class Level1Day extends Level {

    private static Level1Day instance;

    private Level1Day() {
        super(1, 1,1,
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

    }

    @Override
    protected void initZombies() {

    }
}
