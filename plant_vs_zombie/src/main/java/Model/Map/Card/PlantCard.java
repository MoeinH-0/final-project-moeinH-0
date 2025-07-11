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

    public PlantCard(Image cardImage, Image selectedCardImage, Image waitingCardImage,
                     Image normalPlantImage, Image transparentPlantImage) {

        this.cardImage = cardImage;
        this.selectedCardImage = selectedCardImage;
        this.waitingCardImage = waitingCardImage;
        this.normalPlantImage = normalPlantImage;
        this.transparentPlantImage = transparentPlantImage;
    }

    public Image getCardImage() {
        return cardImage;
    }

    public Image getSelectedCardImage() {
        return cardImage;
    }

    public Image getTransparentCardImage() {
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

    abstract public Plant getPlant(double posX, int row);

    abstract public void loadPlant(Plant plant);

}
