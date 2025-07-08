package Model.Map;

import Controller.Other.ImageController;
import javafx.scene.image.Image;

public class FogMap extends MapInfo{

    private static FogMap instance;

    public static FogMap getFogMap(){
        if (instance == null)
            instance = new FogMap();
        return instance;
    }

    private FogMap() {
        super(ImageController.getImage("/map/others/Background_3.jpg"),
                ImageController.getImage("/map/others/poolnight_gameover_interior_overlay.png"));
    }
}
