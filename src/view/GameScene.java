package view;

import javafx.scene.Scene;

/**
 * This class represents the game scene. It's fast and easy to change resolution, too.
 */
public class GameScene extends Scene {

    /**
     * Constructor for the scene.
     * @param width The width of the scene.
     * @param height The height of the scene.
     */
    public GameScene(final double width, final double height) {
        super(new GameView(height, width), width, height);
    }

}
