package Model.Card;

import Model.Plant.Attacker.PuffShroom;
import Model.Plant.Plant;

public class PuffShroomCard extends Card {


    public PuffShroomCard() {
        super(cardImage,
                selectedCardImage,
                waitingCardImage,
                normalPlantImage,
                transparentPlantImage);
    }

    @Override
    public Plant getPlant() {
        return new PuffShroom();
    }

    @Override
    public void addPlant(Plant plant) {

    }
}
