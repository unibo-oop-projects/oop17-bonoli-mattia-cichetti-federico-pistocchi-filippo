package view.sound;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javafx.application.Platform;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import view.View;
import view.ViewImpl;
import view.ViewImpl.GameScreen;

/**
 * A class that manages the reproduction of sounds.
 */
public class SoundManager {

    private final Map<GameScreen, MediaPlayer> links;
    private Optional<MediaPlayer> currentlyPlaying;
    private final MediaPlayer winFanfare;

    /**
     * Default constructor.
     * @param v The view this SoundManager is attached to.
     */
    public SoundManager(final View v) {
        this.links = new HashMap<>();
        /****** DEFAULT INITIALIZATION ******/
        links.put(GameScreen.GAME, new MediaPlayer(new Media(this.getClass().getResource("/sound/fronett.mp3").toExternalForm())));
        links.put(GameScreen.ENDMENU, new MediaPlayer(new Media(this.getClass().getResource("/sound/you_have_died.mp3").toExternalForm())));
        links.put(GameScreen.MAINMENU, new MediaPlayer(new Media(this.getClass().getResource("/sound/menu.mp3").toExternalForm())));
        links.entrySet().forEach(e -> e.getValue().setCycleCount(Integer.MAX_VALUE));

        /****** PERSONAL SETTINGS ******/
        links.get(GameScreen.ENDMENU).setCycleCount(1);
        this.winFanfare = new MediaPlayer(new Media(this.getClass().getResource("/sound/win.mp3").toExternalForm()));
        Platform.runLater(() -> v.getController().getGameLogic().registerAdvancedObserver(i -> playWin()));

        currentlyPlaying = Optional.empty();
    }

    /**
     * Plays the background sound of this particular GameScreen in a Thread.
     * @param s the GameScreen
     */
    public void play(final GameScreen s) {
        Thread player = new Thread(() -> {
            if (links.containsKey(s)) {
                if (currentlyPlaying.isPresent()) {
                    if (!currentlyPlaying.get().equals(links.get(s))) {
                        currentlyPlaying.get().stop();
                    }
                }
                currentlyPlaying = Optional.of(links.get(s));
                currentlyPlaying.get().play();
            }
        });
        player.start();
    }

    /**
     * Plays a winning fanfare.
     */
    public void playWin() {
        Thread winPlayer = new Thread(() -> {
            if (currentlyPlaying.isPresent()) {
                currentlyPlaying.get().stop();
                currentlyPlaying = Optional.of(winFanfare);
                currentlyPlaying.get().play();
                try {
                    Thread.sleep((long) winFanfare.getTotalDuration().toMillis());
                } catch (Exception e) {
                }
            }
        });
        winPlayer.start();
        if (currentlyPlaying.get().equals(winFanfare)) {
            play(GameScreen.GAME);
        }
    }

    /**
     * Stops all sounds.
     */
    public void end() {
        links.entrySet().forEach(m -> m.getValue().stop());
    }
}
