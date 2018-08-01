package view.menu;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import view.MainClass;
/**
 * end menu.
 */
public class EndMenu extends BorderPane {

    public EndMenu() {
        final Label points = new Label();
        final TextField username = new TextField();
        final Button save = new Button("SAVE");
        final Button leaderboardMenu = new Button("LEADERBOARD");
        final Button mainMenu = new Button();
        final HBox inputBox = new HBox(username, save);
        final HBox bottomBox = new HBox(leaderboardMenu, mainMenu);
        //todo: set label point label with value from controller
        setTop(points);
        setCenter(inputBox);
        setBottom(bottomBox);
        leaderboardMenu.setOnAction(e -> MainClass.getMenuScene().setLeaderMenu());
        mainMenu.setOnAction(e -> MainClass.getMenuScene().setMainMenu());
        save.setOnAction(e -> { });
        //add new leaerboard entry, if username is empty show alert
    }

}
