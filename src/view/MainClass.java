package view;

import javafx.application.Application;
import javafx.stage.Stage;
import view.menu.MenuScene;

/**
 * Main class of the app, it contains the main stage.
 */
public class MainClass extends Application {

    private static Stage mainStage;
    private static MenuScene menuScene = new MenuScene();
    private static GameScene gameScene = new GameScene();
    /**
     * start method of the app, it sets the stage.
     * @param primaryStage 
     */
    public void start(final Stage primaryStage) {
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
}
