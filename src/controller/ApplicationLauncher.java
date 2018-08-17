package controller;

import javafx.application.Application;
import javafx.stage.Stage;
import model.GameLogic;
import model.GameLogicImpl;
import view.View;
import view.ViewImpl;

/**
 * App launcher.
 */
public class ApplicationLauncher extends Application {

    private Controller c;

    /**
     * Starts the application.
     * @param args additional command-line arguments
     */
    public static void main(final String[] args) {
        launch(args);
    }

    /**
     * JavaFX application starting point.
     */
    @Override
    public void start(final Stage primaryStage) throws Exception {
        final View view = new ViewImpl(primaryStage);
        final GameLogic game = new GameLogicImpl();
        final Controller controller = new ControllerImpl(view, game);
        c = controller;
        view.setController(controller);
        view.startMenu();
    }
    /**
     * closure action.
     */
    @Override
    public void stop() {
        c.stopGame();
        c.getLeaderboardManager().updateFile();
    }
}
