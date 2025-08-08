package Model.Database;

import Model.Account.Player;
import Model.Level.Day.Level1Day;
import Model.Level.Day.Level2Day;
import Model.Level.Day.Level3Day;
import Model.Level.Night.*;
import Model.Map.Card.*;
import Model.Level.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class DataBase {

    private static DataBase instance;

    private final Connection connection;
    private final ArrayList<ArrayList<Level>> levels;
    private final ArrayList<PlantCard> allPlantCards;
    private Player currentPlayer;
    private boolean isMuted = false;

    private DataBase() throws SQLException {
        connection = DriverManager.getConnection
                ("jdbc:mysql://localhost/plantvszombie", "root", "123");

        levels = new ArrayList<>();
        allPlantCards = new ArrayList<>();
        initLevels();
        initAllPlantCards();
    }

    public static DataBase getDataBase() throws SQLException {
        if (instance == null)
            instance = new DataBase();
        return instance;
    }


    private void initLevels() {

        ArrayList<Level> DayLevels = new ArrayList<>();
        DayLevels.add(Level1Day.getLevel1Day());
        DayLevels.add(Level2Day.getLevel2Day());
        DayLevels.add(Level3Day.getLevel3Day());

        ArrayList<Level> NightLevels = new ArrayList<>();
        NightLevels.add(Level1Night.getLevel1Night());
        NightLevels.add(Level2Night.getLevel2Night());
        NightLevels.add(Level3Night.getLevel3Night());

        levels.add(DayLevels);
        levels.add(NightLevels);
    }

    public void initAllPlantCards() {
        allPlantCards.add(PeaShooterCard.getPeaShooterCard());
        allPlantCards.add(SunflowerCard.getSunflowerCard());
        allPlantCards.add(CherryBombCard.getCherryBombCard());
        allPlantCards.add(WallNutCard.getWallNutCard());
        allPlantCards.add(SnowPeaCard.getSnowPeaCard());
        allPlantCards.add(RepeaterCard.getInstance());
        allPlantCards.add(PuffShroomCard.getPuffShroomCard());
        allPlantCards.add(SunShroomCard.getSunShroomCard());
        allPlantCards.add(FumeShroomCard.getFumeShroomCard());
        allPlantCards.add(ScaredyShroomCard.getScaredyShroomCard());
        allPlantCards.add(IceShroomCard.getIceShroomCard());
        allPlantCards.add(DoomShroomCard.getDoomShroomCard());
    }

    public Connection getConnection() {
        return connection;
    }

    public ArrayList<ArrayList<Level>> getLevels() {
        return levels;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public ArrayList<PlantCard> getAllPlantCards() {
        return allPlantCards;
    }

    public boolean isMuted() {
        return isMuted;
    }

    public void setMuted(boolean muted) {
        isMuted = muted;
    }
}
