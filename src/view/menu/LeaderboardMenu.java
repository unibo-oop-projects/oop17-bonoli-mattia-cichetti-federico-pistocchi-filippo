package view.menu;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import view.MainClass;

/**
 * layout for leaderboard menu.
 */
public class LeaderboardMenu extends BorderPane {

    private List<Label> labels;

    /**
     * 
     */
    public LeaderboardMenu() {
            labels = new ArrayList<>();
            Button back = new Button("BACK");
            Button reset = new Button("RESET");
            VBox scoreBox = new VBox();
            HBox btnBox = new HBox(back, reset);
            scoreBox.getChildren().addAll(labels);
            scoreBox.setSpacing(40);

            scoreBox.setAlignment(Pos.CENTER);
            setCenter(scoreBox);
            setBottom(btnBox);
            btnBox.setAlignment(Pos.CENTER);
            btnBox.setSpacing(50);
            HBox.setMargin(back, new Insets(50));
            setAlignment(btnBox, Pos.BOTTOM_CENTER);
            back.setOnAction(e -> MainClass.getMenuScene().setMainMenu());
    }

}
