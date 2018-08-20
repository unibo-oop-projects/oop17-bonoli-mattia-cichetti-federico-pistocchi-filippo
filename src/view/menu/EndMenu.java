package view.menu;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import utilities.Pair;
import view.AbstractScene;
import view.View;
import view.ViewImpl;
/**
 * end menu.
 */
public class EndMenu extends AbstractScene {

    private int points;
    private final View view;
    private final Label pointsLabel;
    private final HBox inputBox;
    private final HBox bottomBox;
    private final Button save;
    /**
     * @param width of the scene
     * @param height of the scene
     * @param v view reference
     */
    public EndMenu(final double width, final double height, final View v) {
        super(new BorderPane(), width, height);
        view = v;
        final BorderPane pane = (BorderPane) getRoot();
        pointsLabel = new Label();
        final ImageView gameOver = new ImageView();
        final TextField username = new TextField();
        save = new Button("SAVE");
        final Button leaderboardMenu = new Button("LEADERBOARD");
        final Button mainMenu = new Button("MENU");
        final Button exit = new Button("EXIT");
        inputBox = new HBox(username, save);
        bottomBox = new HBox(leaderboardMenu, mainMenu);
        final VBox topBox = new VBox(gameOver, pointsLabel);
        gameOver.setId("gameOverImage");
        gameOver.setFitHeight(height / 10);
        gameOver.setFitWidth(width);
        pointsLabel.setId("points-label");
        topBox.setId("end-menu-topbox");
        bottomBox.setId("end-menu-bottombox");
        pane.setTop(topBox);
        topBox.setAlignment(Pos.BASELINE_CENTER);
        pane.setCenter(inputBox);
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setSpacing(40);
        BorderPane.setAlignment(inputBox, Pos.CENTER);
        pane.setBottom(bottomBox);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setSpacing(50);
        bottomBox.setVisible(false);
        leaderboardMenu.setOnAction(e -> view.changeScene(ViewImpl.GameScreen.LEADERBOARD).initialize());
        mainMenu.setOnAction(e -> view.changeScene(ViewImpl.GameScreen.MAINMENU));
        save.setOnAction(e -> {
            if (username.getText().isEmpty()) {
                //add notification
                System.out.println("not value");
            } else {
                bottomBox.setVisible(true);
                view.getController().getLeaderboardManager().addScore(new Pair<>(username.getText(), points));
                save.setDisable(true);
                username.clear();
            }
        });
        exit.setOnAction(e -> Platform.exit());
    }

    @Override
    public void initialize() { 
        save.setDisable(false);
        bottomBox.setVisible(false);
        points = view.getController().getLeaderboardManager().getPartialScore();
        pointsLabel.setText(String.valueOf(points));
        if (view.getController().getLeaderboardManager().checkScore(points)) {
            inputBox.setVisible(true);
        } else {
            inputBox.setVisible(false);
            bottomBox.setVisible(true);
        }
    }

}
