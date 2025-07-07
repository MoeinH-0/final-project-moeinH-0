package Model.Card;

import Model.Plant.*;
import Model.Plant.Explosive.CherryBomb;

public class CherryBombCard extends Card {


    @Override
    public Plant getPlant() {
        return new CherryBomb();
    }

    @Override
    public void addPlant(Plant plant) {

    }
}
