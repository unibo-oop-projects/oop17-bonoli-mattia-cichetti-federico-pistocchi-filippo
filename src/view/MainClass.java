package view;

import java.util.HashSet;
import java.util.Set;

import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import javafx.stage.Stage;
import utilities.Pair;
import view.menu.MenuScene;

/**
 * Main class of the app, it contains the main stage.
 */
public class MainClass extends Application {

    private static Stage mainStage;
    private static MenuScene menuScene;
    private static GameScene gameScene;
    private static Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
    private static final double HEIGHT_MULTIPLIER = 1.2;
    private static final double WIDTH_MULTIPLIER = 3;
    /**
     * start method of the app, it sets the stage.
     * @param primaryStage 
     */
    public void start(final Stage primaryStage) {
        menuScene = new MenuScene(getExecutionWidth(), getExecutionHeight());
        gameScene = new GameScene(getExecutionWidth(), getExecutionHeight());

        mainStage = primaryStage;
        mainStage.centerOnScreen();
        mainStage.setTitle("FROGGER");
        mainStage.setResizable(true);
        mainStage.setScene(menuScene);
        mainStage.show();
    }
    /**
     * launch the app.
     * @param args optional arguments.
     */
    public static void main(final String[] args) {
        launch(args);
    }

    /**
     * Give Access to the mainStage.
     * @return mainStage
     */
    public static Stage getStage() {
        return mainStage;
    }
    /**
     * Give access to the menuScene.
     * @return menuScene
     */
    public static MenuScene getMenuScene() {
        return menuScene;
    }

    /**
     * Gives access to the gameScene.
     * @return gameScene
     */
    public static GameScene getGameScene() {
        return gameScene;
    }

    /**
     * Calculates the execution height depending on
     * the screen resolution.
     * @return The height of the game.
     */
    private double getExecutionHeight() {
        return screenBounds.getHeight() / HEIGHT_MULTIPLIER;
    }

    /**
     * Calculates the execution width depending on
     * the screen resolution.
     * @return The width of the game.
     */
    private double getExecutionWidth() {
        return screenBounds.getWidth() / WIDTH_MULTIPLIER;
    }
}
