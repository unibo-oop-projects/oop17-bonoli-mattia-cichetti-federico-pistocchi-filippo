package tests;

import java.util.HashSet;
import java.util.Set;

import javafx.application.Application;
import javafx.stage.Stage;
import view.EntityViewInfo;
import view.GameScene;
import view.TextureLocation;

/**
 * Simple test for the game's main view.
 */
public class TestView extends Application {

    private final GameScene gameScene = new GameScene(800, 550);

    @Override
    public void start(final Stage primaryStage) {
        Set<EntityViewInfo> entities = new HashSet<>();
        entities.add(new EntityViewInfo(0.7, 0.1, TextureLocation.FROG.getUrl(), 2));
        gameScene.drawEntities(entities);

        primaryStage.setScene(gameScene);
        primaryStage.show();
    }

    public static void main(final String[] args) {
        launch(args);
    }
}
