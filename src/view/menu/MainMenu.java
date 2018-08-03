package view.menu;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import view.View;

/**
 * Layout for main menu.
 */
public class MainMenu extends BorderPane {

    /**
     * 
     */
    public MainMenu() {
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
        options.setOnAction(e -> View.getMenuScene().setOptionMenu());
        leaderboard.setOnAction(e -> View.getMenuScene().setLeaderMenu());
        start.setOnAction(e -> { 
                View.getStage().setScene(View.getGameScene());
                View.getStage().centerOnScreen();
                View.getStage().setMinHeight(800);
                View.getStage().setMinWidth(600);
        });
    }

}
