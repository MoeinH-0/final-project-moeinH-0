package Main;

import Controller.Game.GameController;
import Controller.Sound.SoundController;
import Model.Account.Player;
import Model.Database.DataBase;
import Model.Sound.Sound;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;

public class Main extends Application {

    private static Stage mainStage;

    @Override
    public void start(Stage stage) throws IOException {

        mainStage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/Menu/FirstPage.fxml"));
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);
        mainStage.setScene(scene);

        SoundController.getInstance().play();

//        try {
//           startGame();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }

        mainStage.setFullScreen(true);
        mainStage.setFullScreenExitHint("");
        setIcon();
        mainStage.setTitle("Plants vs Zombies");
        mainStage.show();

    }

    public static void main(String[] args) {
        launch();
    }

    public static void setRoot(Parent root) {
        mainStage.getScene().setRoot(root);
    }

    private void setIcon() {

        mainStage.getIcons().add(new Image(Objects.requireNonNull
                (getClass().getResource
                        ("/menu/icon.png")).toExternalForm()));

    }

    private void startGame() throws SQLException {

        DataBase.getDataBase().setCurrentPlayer(new Player("Player1", "1234","email",1));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(0));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(1));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(2));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(3));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(4));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(5));
//        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(6));
//        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(7));
//        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(8));
//        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(9));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(10));
        DataBase.getDataBase().getCurrentPlayer().getOwnedCards().add(DataBase.getDataBase().getAllPlantCards().get(11));
        try {
            GameController.getGameController().startGame(1,1);
        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Scene getScene() {
        return mainStage.getScene();
    }
}