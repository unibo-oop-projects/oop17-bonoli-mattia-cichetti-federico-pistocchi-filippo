package view;

import javafx.beans.value.ObservableDoubleValue;
import javafx.scene.canvas.Canvas;
import javafx.scene.effect.BlendMode;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

/**
 * The default implementation of LaneView.
 * Heavily in development.
 */
public class LaneView extends StackPane {

    /*
     * LaneView is an extension of a StackPane where the background image is drawn.
     * All other entities are drawn on a Canvas right on top of the the StackPane.
     */
    private final Canvas canvas;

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
        canvas = new Canvas();
        canvas.heightProperty().bind(height);
        canvas.widthProperty().bind(width);
        canvas.getGraphicsContext2D().setGlobalBlendMode(BlendMode.SCREEN);
        this.getChildren().add(canvas);
    }

    /**
     * The prepare method is void and is called every time something needs to be drawn. It clears the 
     * list of stack's children
     */
    public void prepare() {
        canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    /**
     *  This method draws the correct entities in the correct position upon the lane.
     * @param width The model-width of the entity to be drawn.
     * @param center Where in the lane to draw the entity.
     * @param img The texture of the entity to draw on the lane.
     */
    public void drawEntity(final Image img, final Double center, final Double width) {
        canvas.getGraphicsContext2D().drawImage(img, center, canvas.getHeight(), 
                                                    width, canvas.getHeight());
    }
}
