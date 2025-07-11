package Controller.Game;

import Main.Main;
import Model.Database.DataBase;
import Model.Level.Level;
import Model.Map.Card.PlantCard;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import javax.smartcardio.Card;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class GameController {

    private static GameController instance;

    private Level currentLevel;
    private boolean isGameRunning = false;
    private final DataBase dataBase;
    private Label sunAmount;
    private AnchorPane anchorPane;
    private ArrayList<PlantCard> currentCards;
    private Card selectedCard = null;
    private ArrayList<Zombie> currentZombies;
    private ArrayList<Plant> currentPlants;

    private GameController() {
        try {
            dataBase = DataBase.getDataBase();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static GameController getGameController() {
        if (instance == null)
            instance = new GameController();
        return instance;
    }

    public void startGame(int chapter, int level) throws IOException, SQLException {

        isGameRunning = true;
        currentZombies = new ArrayList<>();
        currentPlants = new ArrayList<>();
        currentLevel = dataBase.getLevels().get(chapter - 1).get(level - 1);
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Map/Map.fxml"));
        Main.setScene(new Scene(fxmlLoader.load()));
        currentCards = MapController.getMaoController().buildMap(currentLevel);
        if (currentCards.isEmpty())
            MapController.getMaoController().chooseCards();
        loadZombies();
        if (chapter % 2 == 1)
            SunProducer.getInstance().start();
    }

    private void loadZombies() {
        new Thread(() -> {
            for (int i = 0; i < currentLevel.getZombies().size() && isGameRunning; i++) {
                int finalI = i;
                new Thread(() -> {
                    try {
                        Thread.sleep((long) (currentLevel.getZombies()
                                .get(finalI).getSpawnTime() * 1000));
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    currentLevel.getZombies().get(finalI).loadZombie();
                }).start();
            }
        }).start();
    }

    public void setSunAmountLabel(Label sunAmount) {
        this.sunAmount = sunAmount;
    }

    public void setSunAmount(int amount) {
        sunAmount.setText(amount + "");
    }

    public int getSunAmount() {
        return Integer.parseInt(sunAmount.getText());
    }

    public boolean isGameRunning() {
        return isGameRunning;
    }

    public void setAnchorPane(AnchorPane anchorPane) {
        this.anchorPane = anchorPane;
    }

    public AnchorPane getAnchorPane() {
        return anchorPane;
    }

    public ArrayList<PlantCard> getCurrentCards() {
        return currentCards;
    }

    public ArrayList<Zombie> getCurrentZombies() {
        return currentZombies;
    }
}