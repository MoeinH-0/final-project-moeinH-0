package Model.Database;

import Model.Card.Card;
import Model.Zombie.Zombie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class DataBase {

    ArrayList<Card> allCards;
    ArrayList<Zombie> currentZombies;
    Connection connection;

    public DataBase() throws SQLException {
        allCards = new ArrayList<>();
        currentZombies = new ArrayList<>();
        connection = DriverManager.getConnection
                ("jdbc:mysql://localhost/plantvszombie", "root", "123");
    }

    public ArrayList<Card> getAllCards() {
        return allCards;
    }

    public ArrayList<Zombie> getCurrentZombies() {
        return currentZombies;
    }

    public Connection getConnection() {
        return connection;
    }
    public void setCurrentZombies(ArrayList<Zombie> currentZombies) {
        this.currentZombies = currentZombies;
    }
}
