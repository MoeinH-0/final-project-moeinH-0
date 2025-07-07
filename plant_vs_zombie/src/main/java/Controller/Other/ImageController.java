package Controller.Other;

import java.awt.*;
import java.util.Objects;
import javafx.scene.image.Image;

public class ImageController {

    public static Image getImage(String path) {
        return new Image(Objects.requireNonNull(ImageController.class.getResource(path)).toExternalForm());
    }
}
