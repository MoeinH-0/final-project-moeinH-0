package Controller.Game;

import Controller.Account.PlayerController;
import Controller.Sound.SoundController;
import Controller.Zombie.FinalWaveZombieController;
import Main.Main;
import Model.Database.DataBase;
import Model.Level.Level;
import Model.Map.Card.PlantCard;
import Model.Plant.Plant;
import Model.Zombie.FinalWaveZombie;
import Model.Zombie.Zombie;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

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
    private ArrayList<ArrayList<Zombie>> currentZombies;
    private ArrayList<ArrayList<Plant>> currentPlants;
    private ImageView followingPlantImage;
    private MapController mapController;
    private PlayerController playerController;

    {
        try {
            playerController = PlayerController.getPlayerController();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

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
        for (int i = 0; i < 5; i++) {
            currentZombies.add(new ArrayList<>());
            currentPlants.add(new ArrayList<>());
        }
        currentLevel = dataBase.getLevels().get(chapter - 1).get(level - 1);
        mapData = currentLevel.getMapInfo();
        mapImages = currentLevel.getMapImageViews();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Map/Map.fxml"));
        Main.setRoot(fxmlLoader.load());

        SoundController.getInstance().changeMusicToGame();

        followingPlantImage = new ImageView();
        followingPlantImage.setFitHeight(100);
        followingPlantImage.setFitWidth(100);
        followingPlantImage.setPreserveRatio(true);
        followingPlantImage.setMouseTransparent(true);
        initFollowingPlantImage();

        mapController.buildMap(currentLevel);
        mapController.progressBarHandle();
        mapController.showWaves();
        mapController.showFinalWave();

        currentCards = mapController.chooseCards();
        cardImageViews = mapController.getCardImageViews();
        anchorPane.getChildren().addAll(followingPlantImage);
        enablePlantCardSelection();

        loadZombies();
        endGame();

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
                    zombie.getController().activeZombie();
                    try {
                        Thread.sleep(4000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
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
        if (currentLevel.getChapterNumber() == 1)
            SunProducer.getInstance().stop();
        if (isWinner) {
            int chapter = currentLevel.getChapterNumber();
            int level = currentLevel.getLevelNumber();

            if (dataBase.getCurrentPlayer().getOwnedCards().size() ==
                    (6 * (chapter - 1)) + (level * 2)) {
                try {
                    playerController.updateOwnedCardIndex(2);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }

            level++;
            if (level == 4){
                chapter++;
                level = 1;
            }
            try {
                playerController.updateChapterAndLevel(chapter,level);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }else {
            try {
                playerController.updateLoss();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        new Thread(() -> {
            try {
                Thread.sleep(6000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            FXMLLoader fxmlLoader =
                    new FXMLLoader(getClass().getResource("/fxml/Chapters/DayChapter.fxml"));
            Parent root = null;
            try {
                root = fxmlLoader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }

            Parent finalRoot = root;
            Platform.runLater(() -> Main.setRoot(finalRoot));
            SoundController.getInstance().changeMusicToMain();
        }).start();

    }

    private void endGame() {
        new Thread(() -> {
            try {
                try {
                    Thread.sleep((long) currentLevel.getZombies().getLast().getSpawnTime() * 1000 + 5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                while (isGameRunning) {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    if (currentZombies.get(0).isEmpty() &&
                    currentZombies.get(1).isEmpty() &&
                            currentZombies.get(2).isEmpty() &&
                            currentZombies.get(3).isEmpty() &&
                            currentZombies.get(4).isEmpty())

                        endGame(true);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }).start();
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

                    Plant plant = selectedCard.getPlant(tileImage.getLayoutX(),
                            tileImage.getLayoutY(), finalI, finalJ);
                    tileImage.setImage(plant.getPalntImage());
                    plant.getController().activePlant();
                    currentPlants.get(finalI).add(plant);
                    setSunAmount(getSunAmount() - plant.getSunCost());
                    selectedCard = null;
                });

                tileImage.setOnMouseEntered(event -> {
                    if (mapData[finalI][finalJ].equals("empty") && selectedCard != null) {
                        tileImage.setLayoutX
                                (tileImage.getLayoutX() + selectedCard.getImageOffsetX());
                        tileImage.setLayoutY
                                (tileImage.getLayoutY() + selectedCard.getImageOffsetY());
                        tileImage.setImage(selectedCard.getTransparentPlantImage());
                    }
                });

                tileImage.setOnMouseExited(event -> {
                    if (mapData[finalI][finalJ].equals("empty") && selectedCard != null) {
                        tileImage.setImage(null);
                        tileImage.setLayoutX
                                (tileImage.getLayoutX() - selectedCard.getImageOffsetX());
                        tileImage.setLayoutY
                                (tileImage.getLayoutY() - selectedCard.getImageOffsetY());
                    }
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

    public void removePlant(int row, int column) {
        mapData[row][column] = "empty";
        ImageView tileImage = mapImages[row][column];
        tileImage.setImage(null);
        tileImage.setLayoutX(column * 121 + 400);
        tileImage.setLayoutY(row * 144 + 138);
        tileImage.setFitHeight(100);
        tileImage.setFitWidth(100);
        if (row == 2)
            tileImage.setLayoutY(tileImage.getLayoutY() + 13);
        for (int i = 0; i < currentPlants.get(row).size(); i++) {
            Plant plant = currentPlants.get(row).get(i);
            if (plant.getRow() == row && plant.getColumn() == column) {
                currentPlants.get(row).remove(i);
                break;
            }
        }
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
        return currentPlants.get(row);
    }

    public ImageView getPlantImageView(int row, int column) {
        return mapImages[row][column];
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }
}