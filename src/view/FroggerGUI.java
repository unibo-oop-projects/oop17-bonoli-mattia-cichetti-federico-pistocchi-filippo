package view;

import java.util.stream.IntStream;

import javafx.application.Application;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.shape.Rectangle;

/**
 * This is a very primitive view, only meant for testing as of now.
 * 
 */
public class FroggerGUI extends Application {

    private static final int LANE_NUM = 6;
    private static final Integer TIME = 15;
    private IntegerProperty timeSeconds = new SimpleIntegerProperty(TIME * 100);
    private static final int TOTAL_POINTS = 200;
    private int liveNum = 3;

    /**
     * Simply starts the application.
     * @param args optional arguments that are not to be considered.
     */
    public static void main(final String[] args) {
            launch(args);
    }

    @Override
    public final void start(final Stage stage) throws Exception {
        //VBox outer is the root (may replace this with other layouts later on)
        VBox outer = new VBox(10);
        outer.setAlignment(Pos.CENTER);
        outer.setPadding(new Insets(10, 25, 25, 25));
        Scene scene = new Scene(outer, 500, 400);

        //timer is in an HBox right on the top
        HBox timerLine = new HBox();
        timerLine.setAlignment(Pos.TOP_RIGHT);
        GridPane timeGrid = new GridPane();
        timeGrid.setHgap(10);
        //ProgressBar will show the correct remaining time when a timer will be implemented
        ProgressBar timer = new ProgressBar();
        timer.progressProperty().bind(timeSeconds.divide(TIME*100));
        Text timerText = new Text("Timer");
        timeGrid.add(timerText, 0, 0);
        timeGrid.add(timer, 1, 0);
        timerLine.getChildren().add(timeGrid);

        VBox game = new VBox(2);
        game.setAlignment(Pos.CENTER);
        IntStream.range(0, LANE_NUM).mapToObj(i -> new Rectangle(250, 40, Color.AQUAMARINE))
                                                    .forEach(b -> {
                                                            game.getChildren().add(b);
                                                            b.widthProperty().bind(scene.widthProperty());
                                                    });

        BorderPane bottomLine = new BorderPane();
        GridPane points = new GridPane();
        points.setAlignment(Pos.BOTTOM_LEFT);
        points.setHgap(10);
        Label score = new Label();
        score.setText(Integer.toString(TOTAL_POINTS));
        Text pointText = new Text("Score");
        points.add(pointText, 0, 0);
        points.add(score, 1, 0);
        bottomLine.setLeft(points);

        GridPane lives = new GridPane();
        points.setAlignment(Pos.BOTTOM_RIGHT);
        lives.setHgap(5);
        HBox livingRepr = new HBox(10);
        IntStream.range(0, liveNum).mapToObj(i -> new Rectangle(20, 20, Color.DARKGREEN))
        .forEach(b -> {
                livingRepr.getChildren().add(b);
        });
        Text livesText = new Text("Lives");
        lives.add(livesText, 0, 0);
        lives.add(livingRepr, 1, 0);
        bottomLine.setRight(lives);

        outer.getChildren().add(timerLine);
        outer.getChildren().add(game);
        outer.getChildren().add(bottomLine);

        VBox.setVgrow(game, Priority.ALWAYS);

        stage.setTitle("FXML Login");
        stage.setScene(scene);
        stage.show();

        //update method needs to update counter, points and element positions -> list<Rectangle> --> foreach 
        //rectangle, get lane[index of rectangle].get obstacles. get positions + smth
        //smth is needed to make the got positions worthwhile
    }
}
