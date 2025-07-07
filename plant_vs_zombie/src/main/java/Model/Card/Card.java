package Model.Card;

import Model.Plant.Plant;
import javafx.scene.image.Image;

public abstract class Card {

    private final Image cardImage;
    private final Image selectedCardImage;
    private final Image waitingCardImage;
    private final Image normalPlantImage;
    private final Image transparentPlantImage;

    public Card(Image cardImage, Image selectedCardImage, Image waitingCardImage,
                Image normalPlantImage, Image transparentPlantImage) {

        this.cardImage = cardImage;
        this.selectedCardImage = selectedCardImage;
        this.waitingCardImage = waitingCardImage;
        this.normalPlantImage = normalPlantImage;
        this.transparentPlantImage = transparentPlantImage;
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

    abstract public Plant getPlant();

    abstract public void addPlant(Plant plant);

}
