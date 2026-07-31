package Model.Sound;

import javafx.scene.media.Media;

import java.util.Objects;

public class Sound {

    private static Sound instance;

    public static Sound getSound() {
        if (instance == null) {
            instance = new Sound();
        }
        return instance;
    }

    private final Media mainMusic;
    private final Media gameMusic;

    private Sound() {
        mainMusic = new Media(Objects.requireNonNull
                (getClass().getResource
                        ("/music/Main.wav")).toExternalForm());
        gameMusic = new Media(Objects.requireNonNull
                (getClass().getResource
                        ("/music/sound.mp3")).toExternalForm());
    }

    public Media getMainMusic() {
        return mainMusic;
    }

    public Media getGameMusic() {
        return gameMusic;
    }
}
