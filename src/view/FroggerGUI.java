package view;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javafx.application.Application;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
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

    //Static constants
    private static final int LANE_NUM = 6;
    private static final double RATIO = 10;
    private static final double SCENE_HEIGHT = 600;
    private static final double SCENE_WIDTH = 400;
    private static final double CORNER_OFFSET = 3.0;
    private static final int TIME = 15;
    private static final int TOTAL_SCORE = 200;
    //Property for the timer component
    private IntegerProperty timeSeconds = new SimpleIntegerProperty(TIME * 100);
    //Global variables
    private int liveNum = 3;
    private List<StackPane> lanes;

    /**
     * Simply starts the application.
     * @param args optional arguments that are not to be considered.
     */
    public static void main(final String[] args) {
            launch(args);
    }

    //static-access warning is suppressed because we wouldn't be able to call "setXAnchor"
    //methods (which are static methods) without raising a warning otherwise.
    @SuppressWarnings("static-access")
    @Override
    public final void start(final Stage stage) throws Exception {

        //Creating the AnchorPane which controls the outer components of the window
        AnchorPane outer = new AnchorPane();
        //Officially creating the scene too, because its height and width are needed
        //to dynamically set some of the properties
        Scene scene = new Scene(outer, SCENE_HEIGHT, SCENE_WIDTH);

        //A Grid that must be shown in the top-right corner of the window
        GridPane timeGrid = new GridPane();
        timeGrid.setHgap(10);
        //ProgressBar will show the correct remaining time #when a timer will be implemented
        ProgressBar timer = new ProgressBar();
        timer.progressProperty().bind(timeSeconds.divide(TIME * 100));
        Text timerText = new Text("Timer");
        timeGrid.add(timerText, 0, 0);
        timeGrid.add(timer, 1, 0);

        //#Instantiate the list of #StackPanes "lanes" to simulate lanes (will be changed asap)
        lanes = IntStream.range(0, LANE_NUM).mapToObj(i -> new StackPane()).collect(Collectors.toList());
        //viewStack contains all the lanes
        VBox viewStack = new VBox();
        lanes.forEach(l -> {
            //Phony properties for each lane(#StackPane) are set here.
            //A lane (#StackPane) just contains a resizable rectangle for now.
            Rectangle r = new Rectangle();
            r.setFill(Color.AQUAMARINE);
            r.heightProperty().bind(viewStack.heightProperty().divide(LANE_NUM));
            r.widthProperty().bind(viewStack.widthProperty());
            //The rectangle is added to the StackPane (lane) and so are all the objects to be rendered.
            l.getChildren().add(r);
            //Finally, the StackPane is added to the ViewStack.
            viewStack.getChildren().add(l);
        });

        //The following are the elements in the bottom corners of the window.
        //The first component is a GridPane which shows the current score.
        //This will be updated every time the frog progresses forward or does something that involves score changes.
        //This component will be anchored in the bottom-left corner.
        GridPane scoreGrid = new GridPane();
        scoreGrid.setAlignment(Pos.BOTTOM_LEFT);
        scoreGrid.setHgap(10);
        Label score = new Label();
        score.setText(Integer.toString(TOTAL_SCORE));
        Text pointText = new Text("Score");
        scoreGrid.add(pointText, 0, 0);
        scoreGrid.add(score, 1, 0);

        //The second component is another GridPane showing the current remaining lives.
        //This will be updated when a life is lost or gained.
        //This component will be anchored in the bottom-right corner.
        GridPane lives = new GridPane();
        lives.setHgap(5);
        lives.setAlignment(Pos.BOTTOM_RIGHT);
        HBox livingRepr = new HBox(10);
        //#Currently using rectangles to represent lives. Will be modified in the future.
        IntStream.range(0, liveNum).mapToObj(i -> new Rectangle(20, 20, Color.DARKGREEN))
                                                    .forEach(b -> livingRepr.getChildren().add(b));
        Text livesText = new Text("Lives");
        lives.add(livesText, 0, 0);
        lives.add(livingRepr, 1, 0);

        //defining the properties of the outer AnchorPane
        outer.setPadding(new Insets(10, 25, 25, 25));
        //The timeGrid is anchored on the top right with a static offset
        outer.setTopAnchor(timeGrid, CORNER_OFFSET);
        outer.setRightAnchor(timeGrid, CORNER_OFFSET);
        //The score Grid is anchored on the bottom-left corner with the same static offset
        outer.setBottomAnchor(scoreGrid, CORNER_OFFSET);
        outer.setLeftAnchor(scoreGrid, CORNER_OFFSET);
        //The lives Grid is anchored on the bottom-right corner with the same static offset
        outer.setBottomAnchor(lives, CORNER_OFFSET);
        outer.setRightAnchor(lives, CORNER_OFFSET);
        /*  The ListView that contains the lanes in the game is anchored to both the left and
            the right of the window, but also to the top with a sceneHeight/10 offset and 
            to the bottom with the same offset. 1/10 of the window for each "border" is 
            a fair proportion, but it might be changed                                  */
        outer.setLeftAnchor(viewStack, CORNER_OFFSET);
        outer.setRightAnchor(viewStack, CORNER_OFFSET);
        outer.setTopAnchor(viewStack, scene.getHeight() / RATIO);
        outer.setBottomAnchor(viewStack, scene.getHeight() / RATIO);

        //Finally, all corner elements are added to the outer AnchorPane
        outer.getChildren().add(timeGrid);
        outer.getChildren().add(scoreGrid);
        outer.getChildren().add(lives);
        outer.getChildren().add(viewStack);

        //This code forces the stage to keep its aspect ratio.
        //THIS IS NOT OPTIMAL AND STILL HAS A FEW VISUAL GLITCHES.
        //IT'S ALSO QUITE HEAVY ON PERFORMANCE APPARENTLY?
        stage.minWidthProperty().bind(scene.heightProperty().divide(2).multiply(3));
        stage.minHeightProperty().bind(scene.widthProperty().divide(3).multiply(2));

        stage.setTitle("FXML Login");
        stage.setScene(scene);
        stage.show();

        //update method needs to update counter, score and element positions -> list<Rectangle> --> foreach 
        //rectangle, get lane[index of rectangle].get obstacles. get positions + smth
        //smth is needed to make the got positions worthwhile
    }
}
