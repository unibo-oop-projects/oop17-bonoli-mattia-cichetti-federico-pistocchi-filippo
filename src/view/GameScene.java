package view;

import javafx.scene.Scene;

/**
 * This class represents the game scene. It's fast and easy to change resolution, too.
 */
public class GameScene extends Scene {

    private static final int HEIGHT = 945;
    private static final int WIDTH = 700;
    private static final GameView GAME = new GameView(HEIGHT, WIDTH);

    /**
     * Constructor for the scene.
     */
    public GameScene() {
        super(GAME, WIDTH, HEIGHT);
    }

}
