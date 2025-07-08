package Model.Map;

import Controller.Other.ImageController;

public class PoolMap extends MapInfo{

    private static PoolMap instance;

    public static PoolMap getPoolMap(){
        if (instance == null)
            instance = new PoolMap();
        return instance;
    }

    private PoolMap() {
        super(ImageController.getImage("/map/others/Background_2.jpg"),
                ImageController.getImage("/map/others/poolday_gameover_interior_overlay.png"));
    }
}
