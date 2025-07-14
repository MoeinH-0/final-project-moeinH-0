package Controller.Game;

import Controller.Zombie.FinalWaveZombieController;
import Main.Main;
import Model.Database.DataBase;
import Model.Level.Level;
import Model.Map.Card.PlantCard;
import Model.Plant.Plant;
import Model.Zombie.FinalWaveZombie;
import Model.Zombie.Zombie;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Random;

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
    private ArrayList<ArrayList<Zombie>> currentZombies;
    private ArrayList<ArrayList<Plant>> currentPlants;
    private ImageView followingPlantImage;
    private MapController mapController;

    private GameController() {
        try {
            dataBase = DataBase.getDataBase();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        mapController = MapController.getMaoController();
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
        for (int i = 0; i < 5; i++){
            currentZombies.add(new ArrayList<>());
            currentPlants.add(new ArrayList<>());
        }
        currentLevel = dataBase.getLevels().get(chapter - 1).get(level - 1);
        mapData = currentLevel.getMapInfo();
        mapImages = currentLevel.getMapImageViews();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Map/Map.fxml"));
        Main.setScene(new Scene(fxmlLoader.load()));

        followingPlantImage = new ImageView();
        followingPlantImage.setFitHeight(100);
        followingPlantImage.setFitWidth(100);
        followingPlantImage.setPreserveRatio(true);
        followingPlantImage.setMouseTransparent(true);
        initFollowingPlantImage();
        shovelHandle();

        mapController.progressBarHandle();
        mapController.showWaves();
        mapController.showFinalWave();

        currentCards = mapController.buildMap(currentLevel);
        if (currentCards.isEmpty())
            mapController.chooseCards();
        cardImageViews = mapController.getCardImageViews();
        anchorPane.getChildren().addAll(followingPlantImage);
        enablePlantCardSelection();

        loadZombies();
        initFinalWaveZombies();

        if (chapter % 2 == 1)
            SunProducer.getInstance().start();

        initMapTileEvents();


    }

    private void loadZombies() {
        new Thread(() -> {
            for (int i = 0; i < currentLevel.getZombies().size() && isGameRunning; i++) {
                Zombie zombie = currentLevel.getZombies().get(i);
                new Thread(() -> {
                    try {
                        Thread.sleep((long) (zombie.getSpawnTime() * 1000));
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    zombie.loadZombie();
                    currentZombies.get(zombie.getRow()).add(zombie);
                }).start();
            }
        }).start();
    }

    private void enablePlantCardSelection() {
        for (int i = 0; i < currentCards.size(); i++) {
            ImageView imageView = cardImageViews.get(i);
            PlantCard card = currentCards.get(i);

            imageView.setOnMouseClicked(event -> {
                if (getSunAmount() < card.getSunCost())
                    return;
                imageView.setImage(card.getSelectedCardImage());
                followingPlantImage.setImage(card.getNormalPlantImage());
                followingPlantImage.setVisible(true);
                followingPlantImage.toFront();
                selectedCard = card;
            });

        }
    }

    public void endGame(boolean isWinner) throws IOException {
        isGameRunning = false;
        mapController.endGame(isWinner);
        SunProducer.getInstance().stop();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Menu/Menu.fxml"));
        Main.setScene(new Scene(fxmlLoader.load()));

    }

    private void initMapTileEvents() {
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 9; j++) {
                ImageView tileImage = mapImages[i][j];
                tileImage.setFitHeight(100);
                tileImage.setFitWidth(100);
                tileImage.setLayoutX(j * 121 + 400);
                tileImage.setLayoutY(i * 144 + 138);
                if (i == 2)
                    tileImage.setLayoutY(tileImage.getLayoutY() + 13);
                tileImage.setPreserveRatio(true);
                tileImage.setPickOnBounds(true);
                anchorPane.getChildren().add(tileImage);

                int finalI = i;
                int finalJ = j;

                tileImage.setOnMouseClicked(event -> {
                    if (!mapData[finalI][finalJ].equals("empty") || selectedCard == null)
                        return;
                    mapData[finalI][finalJ] = selectedCard.getPlantName();
                    followingPlantImage.setVisible(false);
                    cardImageViews.get(currentCards.indexOf(selectedCard)).
                            setImage(selectedCard.getCardImage());
                    int posX = finalJ * 121 + 400;
                    if (finalI == 2)
                        posX += 13;
                    Plant plant = selectedCard.getPlant(posX, finalI);
                    tileImage.setImage(plant.getPalntImage());
                    selectedCard.loadPlant(plant);
                    currentPlants.get(finalI).add(plant);
                    setSunAmount(getSunAmount() - plant.getSunCost());
                    selectedCard = null;
                });

                tileImage.setOnMouseEntered(event -> {
                    if (mapData[finalI][finalJ].equals("empty") && selectedCard != null)
                        tileImage.setImage(selectedCard.getTransparentPlantImage());
                });

                tileImage.setOnMouseExited(event -> {
                    if (mapData[finalI][finalJ].equals("empty") && selectedCard != null)
                        tileImage.setImage(null);
                });
            }
    }

    private void initFollowingPlantImage() {
        followingPlantImage.setVisible(false);
        Main.getScene().setOnMouseMoved(event -> {
            followingPlantImage.setLayoutX(event.getSceneX() - followingPlantImage.getFitWidth() / 2);
            followingPlantImage.setLayoutY(event.getSceneY() - followingPlantImage.getFitHeight() / 2 - 40);
        });
    }

    public void activeLawnMower(int row) {

    }

    private void shovelHandle() {

    }


    public void setTileEmpty(double posX, int row) {

    }

    private void initFinalWaveZombies() {
        new Thread(() -> {
            for (int i = 0; i < currentLevel.getFinalWaveZombies().size() && isGameRunning; i++) {
                FinalWaveZombie zombie = currentLevel.getFinalWaveZombies().get(i);
                new Thread(() -> {
                    try {
                        Thread.sleep((long) (currentLevel.getFinalWaveSpawnTime() * 1000));
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    FinalWaveZombieController.getInstance().addFinalWaveZombie(zombie);
                    currentZombies.get(zombie.getZombie().getRow()).add(zombie.getZombie());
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

    public ArrayList<Zombie> getCurrentZombies(int row) {
        return currentZombies.get(row);
    }

    public ArrayList<Plant> getCurrentPlants(int row) {

    }
}