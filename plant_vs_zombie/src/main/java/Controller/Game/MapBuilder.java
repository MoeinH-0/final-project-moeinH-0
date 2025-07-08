package Controller.Game;

public class MapBuilder {

    private static MapBuilder instance;

    private MapBuilder() {}

    public static MapBuilder getMapBuilder() {
        if (instance == null)
            instance = new MapBuilder();
        return instance;
    }
}
