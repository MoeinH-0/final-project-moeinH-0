package Model.Map;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class DayMap extends MapInfo{

    private static DayMap instance;

    public static DayMap getDayMap(){
        if (instance == null)
            instance = new DayMap();
        return instance;
    }

    private DayMap() {
        super(ImageController.getImage("/map/day/Background_0.jpg"),
                ImageController.getImage("/map/day/grassday_gameover_interior_overlay.png"));
    }
}
