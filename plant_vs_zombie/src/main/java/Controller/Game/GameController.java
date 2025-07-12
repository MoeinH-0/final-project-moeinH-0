package Controller.Game;

import Main.Main;
import Model.Database.DataBase;
import Model.Level.Level;
import Model.Map.Card.PlantCard;
import Model.Map.MapInfo;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import javax.smartcardio.Card;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class GameController {

    private static GameController instance;


    private Level currentLevel;
    private String[][] mapData;
    private ImageView[][] mapImages;
    private boolean isGameRunning = false;
    private final DataBase dataBase;
    private Label sunAmount;
    private AnchorPane anchorPane;
    private ArrayList<PlantCard> currentCards;
    private ArrayList<ImageView> cardImageViews;
    private PlantCard selectedCard = null;
    private ArrayList<Zombie> currentZombies;
    private ArrayList<Plant> currentPlants;
    private ImageView followingPlantImage;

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
        mapData = currentLevel.getMapInfo();
        mapImages = currentLevel.getMapImageViews();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Map/Map.fxml"));
        Main.setScene(new Scene(fxmlLoader.load()));

        followingPlantImage = new ImageView();
        followingPlantImage.setFitHeight(100);
        followingPlantImage.setFitWidth(100);
        followingPlantImage.setPreserveRatio(true);
        initFollowingPlantImage();

        currentCards = MapController.getMaoController().buildMap(currentLevel);
        if (currentCards.isEmpty())
            MapController.getMaoController().chooseCards();
        cardImageViews = MapController.getMaoController().getCardImageViews();
        anchorPane.getChildren().addAll(followingPlantImage);
        enablePlantCardSelection();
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

    private void enablePlantCardSelection() {
        for (int i = 0; i < currentCards.size(); i++) {
            ImageView imageView = cardImageViews.get(i);
            PlantCard card = currentCards.get(i);

            imageView.setOnMouseClicked(event -> {
                followingPlantImage.setImage(card.getNormalPlantImage());
                followingPlantImage.setVisible(true);
                selectedCard = card;
            });


        }
    }

    private void initMapTileEvents() {

    }

    private void initFollowingPlantImage() {
        followingPlantImage.setVisible(false);
        Main.getScene().setOnMouseMoved(event -> {
            followingPlantImage.setLayoutX(event.getSceneX() - followingPlantImage.getFitWidth() / 2);
            followingPlantImage.setLayoutY(event.getSceneY() - followingPlantImage.getFitHeight() / 2);
        });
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