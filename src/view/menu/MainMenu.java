package view.menu;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import view.MainClass;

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
        options.setOnAction(e -> MainClass.getMenuScene().setOptionMenu());
        leaderboard.setOnAction(e -> MainClass.getMenuScene().setLeaderMenu());

        credits.setOnAction(e -> {
            Alert creditsAlert = new Alert(AlertType.INFORMATION);
            creditsAlert.setTitle("CREDITS");
            creditsAlert.setHeaderText("AUTHORS");
            creditsAlert.setContentText("Bonoli Mattia\nCichetti Federico\nPistocchi Filippo\nSponziello Nicolò");
            creditsAlert.showAndWait();
        });
        start.setOnAction(e -> { 
                MainClass.getStage().setScene(MainClass.getGameScene());
                MainClass.getStage().centerOnScreen();
                MainClass.getStage().setMinHeight(800);
                MainClass.getStage().setMinWidth(600);

        });
    }
}
