package Model.Database;

import Controller.Account.PlayerController;
import Model.Account.Player;
import Model.Level.Day.Level1Day;
import Model.Level.Level;
import Model.Map.Card.*;
import Model.Plant.Plant;
import Model.Plant.SunProducer.Sunflower;
import Model.Zombie.Zombie;
import Model.Level.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class DataBase {

    private static DataBase instance;

    private ArrayList<Zombie> currentZombies;
    private ArrayList<Plant> currentPlants;
    private final Connection connection;
    private final ArrayList<ArrayList<Level>> levels;
    private final ArrayList<PlantCard> allPlantCards;
    private Player currentPlayer;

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
        DayLevels.add();
        DayLevels.add();
        DayLevels.add();

        ArrayList<Level> NightLevels = new ArrayList<>();
        NightLevels.add();
        NightLevels.add();
        NightLevels.add();

        ArrayList<Level> PoolLevels = new ArrayList<>();
        PoolLevels.add();

        ArrayList<Level> FogLevels = new ArrayList<>();
        FogLevels.add();

        ArrayList<Level> RoofLevels = new ArrayList<>();
        RoofLevels.add();

        levels.add(DayLevels);
        levels.add(NightLevels);
        levels.add(PoolLevels);
        levels.add(FogLevels);
        levels.add(RoofLevels);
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

    public ArrayList<Zombie> getCurrentZombies() {
        return currentZombies;
    }

    public ArrayList<ArrayList<Level>> getLevels() {
        return levels;
    }

    public void setCurrentZombies(ArrayList<Zombie> currentZombies) {
        this.currentZombies = currentZombies;
    }

    public ArrayList<Plant> getCurrentPlants() {
        return currentPlants;
    }

    public void setCurrentPlants(ArrayList<Plant> currentPlants) {
        this.currentPlants = currentPlants;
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
}
