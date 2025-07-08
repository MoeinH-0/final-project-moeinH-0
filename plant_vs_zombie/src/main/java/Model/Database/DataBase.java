package Model.Database;

import Model.Level.Day.Level1Day;
import Model.Level.Level;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import Model.Level.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class DataBase {

    private ArrayList<Zombie> currentZombies;
    private ArrayList<Plant> currentPlants;
    private final Connection connection;
    private final ArrayList<ArrayList<Level>> levels;

    public DataBase() throws SQLException {
        connection = DriverManager.getConnection
                ("jdbc:mysql://localhost/plantvszombie", "root", "123");

        levels = new ArrayList<>();
        initLevels();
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
}
