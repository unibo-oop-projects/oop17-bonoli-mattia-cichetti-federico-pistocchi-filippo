package view;

import java.util.List;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

/**
 * The default implementation of LaneView.
 * Heavily in development.
 */
public class LaneViewImpl implements LaneView {

    private final StackPane stack;
    private final ImageView bg;

    /**
     * The constructor for the visual lane. By default a lane is a StackPane with a background image.
     * @param bg The background image for the lane.
     */
    public LaneViewImpl(final ImageView bg) {
        stack = new StackPane();
        this.bg = bg;
    }

    @Override
    /**
     * Implementation for the drawEntites method. 
     */
    public void drawEntities(final List<Double> entities) {
        stack.getChildren().clear();
        stack.getChildren().add(bg);
        bg.setFitHeight(stack.getHeight());
        bg.setFitWidth(stack.getWidth());
    }

}
