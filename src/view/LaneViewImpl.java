package view;

import java.util.List;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

/**
 * The default implementation of LaneView.
 * Heavily in development.
 */
public class LaneViewImpl implements LaneView {

    private final StackPane background;
    private final StackPane stack;
    private final double elementWidth;

    /**
     * The constructor for the visual lane. By default a lane is a StackPane with a background image.
     * @param bg The background image for the lane.
     * @param width The width of the obstacles in this lane.
     */
    public LaneViewImpl(final ImageView bg, final Double width) {
        this.elementWidth = width;
        background = new StackPane(bg);
        bg.fitHeightProperty().bind(background.heightProperty());
        bg.fitWidthProperty().bind(background.widthProperty());
        stack = new StackPane();
        background.getChildren().add(stack);
    }

    /**
     * The prepare method is void and is called every time something needs to be drawn. It clears the 
     * list of stack's children
     */
    private void prepare() {
        stack.getChildren().clear();
    }

    /**
     * Implementation for the drawEntites method. 
     */
    @Override
    public void drawEntities(final List<Double> entities) {
        prepare();
        //TODO
    }

    /**
     * drawFrog() does not call the prepare() method because it's always called after the
     * drawEntities() method.
     */
    @Override
    public void drawFrog(final Double position) {
        //TODO
    }

    @Override
    public StackPane getLane() {
        return this.background;
    }

}
