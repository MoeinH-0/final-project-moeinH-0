package Controller.Account;

import Model.Account.Player;
import Model.Database.DataBase;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class PlayerController {

    DataBase dataBase;
    Connection connection;
    PreparedStatement statement;
    ResultSet result;

    private static PlayerController instance;

    private PlayerController() throws SQLException {
        dataBase = DataBase.getDataBase();
        connection = dataBase.getConnection();
    }

    public static PlayerController getPlayerController() throws SQLException {
        if (instance == null)
            instance = new PlayerController();
        return instance;
    }

    public String signup(String username, String password, String email) throws SQLException {
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            return "The email address you entered is not valid";

        statement = connection.prepareStatement("SELECT * FROM player WHERE email = ?");
        statement.setString(1, email);
        result = statement.executeQuery();
        if (result.next())
            return "This email is already registered";

        statement = connection.prepareStatement("SELECT * From player WHERE username = ?");
        statement.setString(1, username);
        result = statement.executeQuery();
        if (result.next())
            return "This username is already taken";

        statement = connection.prepareStatement(
                "INSERT INTO player (username, password, email) VALUES (?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS);
        statement.setString(1, username);
        statement.setString(2, password);
        statement.setString(3, email);
        statement.executeUpdate();

        result = statement.getGeneratedKeys();
        result.next();
        dataBase.setCurrentPlayer(new Player
                (username, password, email, result.getInt(1)));

        for (int i = 0; i < 2; i++)
            dataBase.getCurrentPlayer().getOwnedCards().add(
                    dataBase.getAllPlantCards().get(i));

        return "Success";

    }

    public String login(String username, String password) throws SQLException {
        statement = connection.prepareStatement("SELECT * FROM player WHERE username = ? AND password = ?");
        statement.setString(1, username);
        statement.setString(2, password);
        result = statement.executeQuery();

        if (result.next()) {
            dataBase.setCurrentPlayer(new Player
                    (username, password, result.getString("email"), result.getInt("ID")));

            for (int i = 0; i <= result.getInt("ownedCardIndex"); i++)
                dataBase.getCurrentPlayer().getOwnedCards().add(
                        dataBase.getAllPlantCards().get(i));
            return "Success";
        } else
            return "Invalid username or password";
    }

    public String updateUsername(String newUsername) throws SQLException {
        statement = connection.prepareStatement("SELECT * FROM player WHERE username = ?");
        statement.setString(1, newUsername);
        result = statement.executeQuery();
        if (result.next())
            return "This username is already taken";

        statement = connection.prepareStatement("UPDATE player SET username = ? WHERE id = ?");
        statement.setString(1, newUsername);
        statement.setInt(2, dataBase.getCurrentPlayer().getID());
        statement.executeUpdate();

        dataBase.getCurrentPlayer().setUsername(newUsername);
        return "Success";
    }

    public void updatePassword(String newPassword) throws SQLException {
        statement = connection.prepareStatement("UPDATE player SET password = ? WHERE id = ?");
        statement.setString(1, newPassword);
        statement.setInt(2, dataBase.getCurrentPlayer().getID());
        statement.executeUpdate();

        dataBase.getCurrentPlayer().setPassword(newPassword);
    }

    public String updateEmail(String newEmail) throws SQLException {
        if (!newEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            return "The email address you entered is not valid";

        statement = connection.prepareStatement("SELECT * FROM player WHERE email = ?");
        statement.setString(1, newEmail);
        result = statement.executeQuery();
        if (result.next())
            return "This email is already registered";

        statement = connection.prepareStatement("UPDATE player SET email = ? WHERE id = ?");
        statement.setString(1, newEmail);
        statement.setInt(2, dataBase.getCurrentPlayer().getID());
        statement.executeUpdate();

        dataBase.getCurrentPlayer().setEmail(newEmail);
        return "Success";
    }

    public String updateChapterAndLevel(int chapter, int level) throws SQLException {
        statement = connection.prepareStatement("UPDATE player SET chapter = ?, level = ? WHERE id = ?");
        statement.setInt(1, chapter);
        statement.setInt(2, level);
        statement.setInt(3, dataBase.getCurrentPlayer().getID());
        statement.executeUpdate();

        dataBase.getCurrentPlayer().setChapter(chapter);
        dataBase.getCurrentPlayer().setLevel(level);
        return "Success";
    }

    public String updateLoss() throws SQLException {
        statement = connection.prepareStatement("UPDATE player SET loss = loss + 1 WHERE id = ?");
        statement.setInt(1, dataBase.getCurrentPlayer().getID());
        statement.executeUpdate();
        dataBase.getCurrentPlayer().setLoss(dataBase.getCurrentPlayer().getLoss() + 1);
        return "Success";
    }

    public void updateOwnedCardIndex(int increment) throws SQLException {
        statement = connection.prepareStatement("UPDATE player SET ownedCardIndex = ownedCardIndex + ? WHERE id = ?");
        statement.setInt(1, increment);
        statement.setInt(2, dataBase.getCurrentPlayer().getID());
        statement.executeUpdate();
        Player currentPlayer = dataBase.getCurrentPlayer();
        for (int i = currentPlayer.getOwnedCards().size();
             i < currentPlayer.getOwnedCards().size() + increment; i++) {
            currentPlayer.getOwnedCards().add(dataBase.getAllPlantCards().get(i));
        }
    }

    public ArrayList<String[]> showScoreBoard() throws SQLException {
        ArrayList<String[]> scoreBoard = new ArrayList<>();
        statement = connection.prepareStatement(
                "SELECT username, chapter, level,loss" +
                        " FROM player ORDER BY chapter DESC, level DESC, loss ASC");

        result = statement.executeQuery();
        while (result.next()) {
            String[] playerData = new String[4];
            playerData[0] = result.getString("username");
            playerData[1] = String.valueOf(result.getInt("chapter"));
            playerData[2] = String.valueOf(result.getInt("level"));
            playerData[3] = String.valueOf(result.getInt("loss"));
            scoreBoard.add(playerData);
        }
        return scoreBoard;
    }

}