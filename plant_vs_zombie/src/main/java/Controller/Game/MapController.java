package Controller.Game;

import Controller.Other.ImageController;
import Model.Database.DataBase;
import Model.Level.Level;
import Model.Map.Card.PlantCard;
import Model.Map.DayMap;
import Model.Map.MapInfo;
import Model.Map.NightMap;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;

import java.sql.SQLException;
import java.util.ArrayList;

public class MapController {

    private static MapController instance;
    private MapInfo mapInfo;
    private HBox cardBar;
    private Label sunAmount;
    private ImageView openedDoorImage;
    private ImageView backGround;
    private AnchorPane anchorPane;
    private ArrayList<ImageView> lawnMowers;
    private Level currentLevel;
    private ArrayList<PlantCard> cards;
    private ArrayList<ImageView> cardImageViews;


    private MapController() {

    }

    public static MapController getMaoController() {
        if (instance == null)
            instance = new MapController();
        return instance;
    }

    public ArrayList<PlantCard> buildMap(Level level) throws SQLException {
        currentLevel = level;
        if (level.getChapterNumber() == 1)
            mapInfo = DayMap.getDayMap();
        else if (level.getChapterNumber() == 2)
            mapInfo = NightMap.getNightMap();

        backGround.setImage(mapInfo.getBackground());
        openedDoorImage.setImage(mapInfo.getOpenedDoorImage());
        backGround.toBack();
        initLawnMowers();

        cards = DataBase.getDataBase().getCurrentPlayer().getOwnedCards();
        if (cards.size() <= 8){
            cardImageViews = new ArrayList<>();
            for (PlantCard card : cards){
                ImageView imageView = new ImageView(card.getCardImage());
                imageView.setFitWidth(67);
                imageView.setFitHeight(97);
                ImageController.setHandCursorOnHover(imageView);
                cardBar.getChildren().add(imageView);
                cardImageViews.add(imageView);
            }
            return cards;
        }
        return new ArrayList<>();
    }

    public ArrayList<PlantCard> chooseCards(){
        return new ArrayList<>();
    }

    public void endGame(boolean isWinner) {
        cardBar.getChildren().clear();
        ImageView imageView;
        
        if (isWinner)
        else
            anchorPane.getChildren().addAll()
    }

    private void initLawnMowers() {
        lawnMowers = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            lawnMowers.add(new ImageView(mapInfo.getLawnmowerImage()));
            lawnMowers.get(i).setFitWidth(108);
            lawnMowers.get(i).setFitHeight(108);
            anchorPane.getChildren().add(lawnMowers.get(i));
        }
        lawnMowers.get(0).setLayoutX(291);
        lawnMowers.get(0).setLayoutY(159);
        lawnMowers.get(1).setLayoutX(291);
        lawnMowers.get(1).setLayoutY(275);
        lawnMowers.get(2).setLayoutX(291);
        lawnMowers.get(2).setLayoutY(422);
        lawnMowers.get(3).setLayoutX(291);
        lawnMowers.get(3).setLayoutY(555);
        lawnMowers.get(4).setLayoutX(274);
        lawnMowers.get(4).setLayoutY(703);
    }

    public void setCardBar(HBox cardBar) {
        this.cardBar = cardBar;
    }

    public void setSunAmount(Label sunAmount) {
        this.sunAmount = sunAmount;
    }


    protected void progressBarHandle(){

    }

    protected void showWaves(){

    }

    protected void showFinalWave(){

    }

    public void setOpenedDoorImage(ImageView openedDoorImage) {
        this.openedDoorImage = openedDoorImage;
    }

    public void setBackGround(ImageView backGround) {
        this.backGround = backGround;
    }

    public void setAnchorPane(AnchorPane anchorPane) {
        this.anchorPane = anchorPane;
    }

    public ArrayList<ImageView> getLawnMowers() {
        return lawnMowers;
    }

    public MapInfo getMapInfo() {
        return mapInfo;
    }

    public ArrayList<ImageView> getCardImageViews() {
        return cardImageViews;
    }
}
