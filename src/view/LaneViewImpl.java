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

    /**
     * The prepare method is void and is called every time something needs to be drawn. It clears the 
     * list of stack's children and adds the background. 
     */
    private void prepare() {
        stack.getChildren().clear();
        stack.getChildren().add(bg);
        bg.setFitHeight(stack.getHeight());
        bg.setFitWidth(stack.getWidth());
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

}
