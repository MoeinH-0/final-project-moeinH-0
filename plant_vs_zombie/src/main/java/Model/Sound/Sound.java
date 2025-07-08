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

    private Sound() {
        mainMusic = new Media(Objects.requireNonNull
                (getClass().getResource
                        ("/music/07. Main Music 01.mp3")).toExternalForm());
    }

    public Media getMainMusic() {
        return mainMusic;
    }
}
