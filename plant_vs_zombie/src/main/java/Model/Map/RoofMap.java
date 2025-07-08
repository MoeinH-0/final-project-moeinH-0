package Model.Map;

import Controller.Other.ImageController;

public class RoofMap extends MapInfo{

    private static RoofMap instance;

    public static RoofMap getRoofMap(){
        if (instance == null)
            instance = new RoofMap();
        return instance;
    }

    private RoofMap() {
        super(ImageController.getImage("/map/others/Background_1.jpg"),
                ImageController.getImage(""));
    }
}
