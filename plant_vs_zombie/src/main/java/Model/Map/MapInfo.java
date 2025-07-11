package Model.Map;

import Controller.Other.ImageController;
import javafx.scene.image.Image;
import java.awt.*;

public abstract class MapInfo {


    private final double cellWidth;
    private final double cellHeight;
    private final Image lostScreen;
    private final Image winImage;
    private final Image lawnmowerImage;
    private final Image lawnmowerActivatedImage;
    private final Image background;
    private final Image openedDoorImage;
    private final Image sunImage;

    MapInfo(Image background, Image openedDoorImage) {

        this.cellWidth = 121.0;
        this.cellHeight = 144.0;
        this.background = background;
        this.openedDoorImage = openedDoorImage;

        lostScreen =
                ImageController.getImage("/map/common/lost_screen.png");

        winImage =
                ImageController.getImage("/map/common/win.png");

        lawnmowerImage =
                ImageController.getImage("/map/common/lawnmower.gif");

        lawnmowerActivatedImage =
                ImageController.getImage("/map/common/lawnmowerActivated.gif");

        sunImage =
                ImageController.getImage("/map/common/Sun.gif");
    }

    public double getCellWidth() {
        return cellWidth;
    }

    public double getCellHeight() {
        return cellHeight;
    }

    public Image getLostScreen() {
        return lostScreen;
    }

    public Image getWinImage() {
        return winImage;
    }

    public Image getLawnmowerImage() {
        return lawnmowerImage;
    }

    public Image getLawnmowerActivatedImage() {
        return lawnmowerActivatedImage;
    }

    public Image getBackground() {
        return background;
    }

    public Image getOpenedDoorImage() {
        return openedDoorImage;
    }

    public Image getSunImage() {
        return sunImage;
    }
}
