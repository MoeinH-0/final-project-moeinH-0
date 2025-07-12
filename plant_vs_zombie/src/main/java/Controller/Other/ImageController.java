package Controller.Other;

import java.awt.*;
import java.util.Objects;

import javafx.scene.Cursor;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ImageController {

    public static Image getImage(String path) {
        return new Image(Objects.requireNonNull(ImageController.class.getResource(path)).toExternalForm());
    }

    public static void setHandCursorOnHover(ImageView imageView){
        imageView.setOnMouseEntered(event -> {imageView.setCursor(Cursor.HAND);});
        imageView.setOnMouseExited(event -> {imageView.setCursor(Cursor.DEFAULT);});
    }
}
