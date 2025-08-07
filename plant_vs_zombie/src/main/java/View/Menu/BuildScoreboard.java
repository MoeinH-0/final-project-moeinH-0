package View.Menu;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class BuildScoreboard {

    @FXML
    private Label chapterLabel;

    @FXML
    private Label levelLabel;

    @FXML
    private Label lossLabel;

    @FXML
    private Label usernameLabel;

    private static String username;
    private static String chapter;
    private static String level;
    private static String loss;
    private static boolean isCurrentPlayer;

    public static void setPlayersInfo(String username, String chapter,
                                      String level, String loss, boolean isCurrentPlayer) {
        BuildScoreboard.username = username;
        BuildScoreboard.chapter = chapter;
        BuildScoreboard.level = level;
        BuildScoreboard.loss = loss;
        BuildScoreboard.isCurrentPlayer = isCurrentPlayer;
    }

    @FXML
    void initialize() {
        usernameLabel.setText(username);
        chapterLabel.setText(chapter);
        levelLabel.setText(level);
        lossLabel.setText(loss);
        if (isCurrentPlayer) {
            usernameLabel.setTextFill(Color.BLACK);
            chapterLabel.setTextFill(Color.BLACK);
            levelLabel.setTextFill(Color.BLACK);
            lossLabel.setTextFill(Color.BLACK);
        } else {
            usernameLabel.setTextFill(Color.WHITE);
            chapterLabel.setTextFill(Color.WHITE);
            levelLabel.setTextFill(Color.WHITE);
            lossLabel.setTextFill(Color.WHITE);
        }
    }
}
