package Controller.Sound;

import Model.Sound.Sound;
import javafx.application.Platform;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundController {

    private final Media mainMusic;
    private final Media gameMusic;
    private MediaPlayer musicPlayer;
    private boolean isMusicPlaying = true;

    private static SoundController soundController;

    public static SoundController getInstance() {
        if (soundController == null)
            soundController = new SoundController();
        return soundController;
    }

    private SoundController() {
        mainMusic = Sound.getSound().getMainMusic();
        gameMusic = Sound.getSound().getGameMusic();

        musicPlayer = new MediaPlayer(mainMusic);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
    }

    public void play() {
        musicPlayer.play();
        isMusicPlaying = true;
    }
    public void pause() {
        musicPlayer.pause();
        isMusicPlaying = false;
    }
    public void changeMusicToMain() {
        if (!isMusicPlaying)
            return;
        Platform.runLater(()->{
            musicPlayer.dispose();
            musicPlayer = new MediaPlayer(mainMusic);
            musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            musicPlayer.play();
        });
    }
    public void changeMusicToGame() {
        if (!isMusicPlaying)
            return;
        Platform.runLater(()->{
            musicPlayer.dispose();
            musicPlayer = new MediaPlayer(gameMusic);
            musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            musicPlayer.play();
        });
    }

    public boolean isMusicPlaying() {
        return isMusicPlaying;
    }
}
