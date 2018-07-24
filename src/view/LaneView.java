package view;

import java.util.List;

import javafx.beans.value.ObservableDoubleValue;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import utilities.Pair;

/**
 * The default implementation of LaneView.
 * Heavily in development.
 */
public class LaneView extends StackPane {

    private final StackPane stack;

    /**
     * The constructor for the visual lane. By default a lane is a StackPane with a background image.
     * @param bg Background image for the lane
     * @param height observable height of the lane
     * @param width observable width of the lane
     */
    public LaneView(final ImageView bg, final ObservableDoubleValue height, final ObservableDoubleValue width) {
        bg.fitHeightProperty().bind(height);
        bg.fitWidthProperty().bind(width);
        bg.setSmooth(true);
        this.getChildren().add(bg);
        stack = new StackPane();
        this.getChildren().add(stack);
    }

    /**
     * The prepare method is void and is called every time something needs to be drawn. It clears the 
     * list of stack's children
     */
    public void prepare() {
        stack.getChildren().clear();
    }

    /**
     *  This method draws the correct entities in the correct position upon the lane. It does not draw
     *  the frog, as it might not be on the lane currently.
     *  @param e the ImageView of the entity to draw and its position on the lane.
     */
    public void drawEntity(final Pair<ImageView, Double> e) {
        //TODO
    }

    /**
     * Draws the frog in this lane at the specified position. It's only called if the frog is on this lane.
     * It's always called after the drawEntities method so no preparation is needed.
     * @param position The current position of the frog in the lane.
     */
    public void drawFrog(final Double position) {
        //TODO
    }
}
