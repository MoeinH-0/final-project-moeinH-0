package Model.Map;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class NightMap extends MapInfo{

    private static NightMap instance;

    public static NightMap getNightMap(){
        if (instance == null)
            instance = new NightMap();
        return instance;
    }

    private NightMap() {
        super(ImageController.getImage("/map/night/Background_1.jpg"),
                ImageController.getImage("/map/night/grassnight_gameover_interior_overlay.png"));
    }
}
