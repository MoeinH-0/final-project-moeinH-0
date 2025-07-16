package Model.Map.Card;

import Model.Plant.Plant;
import javafx.scene.image.Image;

public abstract class PlantCard {

    private final Image cardImage;
    private final Image selectedCardImage;
    private final Image waitingCardImage;
    private final Image normalPlantImage;
    private final Image transparentPlantImage;
    private boolean isPurchasable = false;
    private boolean isCoolingDown = false;
    private final int sunCost;
    private final String plantName;

    public PlantCard(Image cardImage, Image selectedCardImage, Image waitingCardImage,
                     Image normalPlantImage, Image transparentPlantImage, int sunCost, String plantName) {

        this.cardImage = cardImage;
        this.selectedCardImage = selectedCardImage;
        this.waitingCardImage = waitingCardImage;
        this.normalPlantImage = normalPlantImage;
        this.transparentPlantImage = transparentPlantImage;
        this.sunCost = sunCost;
        this.plantName = plantName;
    }

    public Image getCardImage() {
        return cardImage;
    }

    public Image getSelectedCardImage() {
        return selectedCardImage;
    }
    public Image getWaitingCardImage() {
        return waitingCardImage;
    }

    public Image getNormalPlantImage() {
        return normalPlantImage;
    }

    public Image getTransparentPlantImage() {
        return transparentPlantImage;
    }

    public int getSunCost() {
        return sunCost;
    }

    public boolean isPurchasable() {
        return isPurchasable;
    }

    public void setPurchasable(boolean purchasable) {
        isPurchasable = purchasable;
    }

    public boolean isCoolingDown() {
        return isCoolingDown;
    }

    public void setCoolingDown(boolean coolingDown) {
        isCoolingDown = coolingDown;
    }

    public String getPlantName() {
        return plantName;
    }


    public double getImageOffsetX() {
        return 0;
    }

    public double getImageOffsetY() {
        return 0;
    }

    public double getImageWidthOffset() {
        return 0;
    }

    public double getImageHeightOffset() {
        return 0;
    }

    abstract public Plant getPlant(double posX,double posY, int row,int column);
}
