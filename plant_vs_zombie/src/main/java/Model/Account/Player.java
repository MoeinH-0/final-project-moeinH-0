package Model.Account;

import Model.Map.Card.PlantCard;

import java.util.ArrayList;

public class Player extends Account {

    private int chapter;
    private int level;
    private final ArrayList<PlantCard> ownedPlantCards;

    public Player(String username, String password, String email,
                  int ID, int chapter, int level) {
        super(username, password, email, ID);

        this.chapter = chapter;
        this.level = level;
        this.ownedPlantCards = new ArrayList<>();
    }

    public Player(String username, String password,
                  String email, int ID) {
        this(username, password, email, ID, 1, 1);
    }

    public int getChapter() {
        return chapter;
    }

    public void setChapter(int chapter) {
        this.chapter = chapter;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public ArrayList<PlantCard> getOwnedCards() {
        return ownedPlantCards;
    }
}
