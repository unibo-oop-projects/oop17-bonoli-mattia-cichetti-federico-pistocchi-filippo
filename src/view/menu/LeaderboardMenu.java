package view.menu;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import view.View;
import view.ViewImpl;

/**
 * layout for leaderboard menu.
 */
public class LeaderboardMenu extends Scene {

    private List<Label> labels;

    /**
     * 
     */
    public LeaderboardMenu(final double width, final double height, final View v) {
        super(new BorderPane(), width, height);
        final View view = v;
        final BorderPane pane = (BorderPane) getRoot();
        labels = new ArrayList<>();
        final Label msg = new Label("No score yet");
        Button back = new Button("BACK");
        Button reset = new Button("RESET");
        VBox scoreBox = new VBox();
        HBox btnBox = new HBox(back, reset);
        HBox infoLabel = new HBox(msg);
        scoreBox.getChildren().addAll(labels);
        scoreBox.setSpacing(40);
        pane.setTop(infoLabel);
        infoLabel.setAlignment(Pos.CENTER);

        if (labels.isEmpty()) {
            msg.setVisible(true);
        } else {
            msg.setVisible(false);
        }
        
        scoreBox.setAlignment(Pos.CENTER);
        pane.setCenter(scoreBox);
        pane.setBottom(btnBox);
        btnBox.setAlignment(Pos.CENTER);
        btnBox.setSpacing(50);
        HBox.setMargin(back, new Insets(50));
        BorderPane.setAlignment(btnBox, Pos.BOTTOM_CENTER);
        back.setOnAction(e -> view.changeScene(ViewImpl.GameScreen.MAINMENU));
    }

}
