package View.Menu;

import Main.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class FirstPageController {

    @FXML
    void mouseClick(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Menu/Welcome.fxml"));
        Main.setRoot(fxmlLoader.load());
    }

}
