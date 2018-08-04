package view.menu;

import java.util.Arrays;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import view.GameScene;
import view.MainClass;
import view.TextureLocation;
import view.ViewableEntity;

/**
 * Layout for main menu.
 */
public class MainMenu extends BorderPane {

    /**
     * @param width The width of the stage.
     * @param height The height of the stage.
     */
    public MainMenu(final double width, final double height) {
        Text logo = new Text("FROGGER");
        Button start = new Button("START GAME");
        Button options = new Button("OPTIONS");
        Button leaderboard = new Button("LEADERBOARD");
        Button exit = new Button("EXIT");
        Button credits = new Button("CREDITS");
        VBox box = new VBox(start, options, leaderboard, exit);
        box.setAlignment(Pos.CENTER);
        box.setSpacing(30);

        setTop(logo);
        setAlignment(logo, Pos.BASELINE_CENTER);
        setCenter(box);
        setBottom(credits);
        setAlignment(credits, Pos.BOTTOM_RIGHT);

        exit.setOnAction(e -> Platform.exit());
        options.setOnAction(e -> MainClass.getMenuScene().setOptionMenu());
        leaderboard.setOnAction(e -> MainClass.getMenuScene().setLeaderMenu());
        start.setOnAction(e -> { 
                GameScene s = MainClass.getGameScene();
                MainClass.getStage().setScene(s);
                MainClass.getStage().centerOnScreen();
                MainClass.getStage().setMinHeight(height);
                MainClass.getStage().setMinWidth(width);
                s.initialize();

                //this is an example of how to initially draw the frog 
                s.drawEntities(Arrays.asList(new ViewableEntity(45, 10, TextureLocation.FROG.getUrl(), 12)));
        });
    }

}
