package view;

import javafx.beans.value.ObservableDoubleValue;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.BlendMode;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

/**
 * The default implementation of LaneView.
 * Heavily in development.
 */
public class LaneView extends StackPane {

    /*
     * LaneView is an extension of a StackPane where the background image is drawn.
     * All other entities are drawn on a canvas right on top of the the StackPane.
     */
    private final Canvas canvas;
    private ObservableDoubleValue sHeight;
    private ObservableDoubleValue sWidth;

    /**
     * The constructor for the visual lane. 
     * By default a lane is a StackPane with a background image 
     * and an AnchorPane keeping drawn entities in place.
     * @param bg Background image for the lane
     * @param height Observable height of the grid cell that contains the lane
     * @param width Observable width of the grid cell that contains the lane
     */
    public LaneView(final ImageView bg, final ObservableDoubleValue height, final ObservableDoubleValue width) {
        this.sHeight = height;
        this.sWidth = width;

        bg.fitHeightProperty().bind(height);
        bg.fitWidthProperty().bind(width);
        bg.setSmooth(true);

        canvas = new Canvas(height.doubleValue(), width.doubleValue());

        this.getChildren().add(bg);
        this.getChildren().add(canvas);
    }

    /**
     * The prepare method is void and is called every time something needs to be drawn. 
     * It clears the list of AnchorPane's children
     */
    public void prepare() {
        getGC().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    /**
     * This method draws the correct entities in the correct position upon the lane.
     * @param width The model-width of the entity to be drawn.
     * @param center Where in the lane to draw the entity.
     * @param img The texture of the entity to draw on the lane.
     */
    public void drawEntity(final Image img, final Double center, final Double width) {
        GraphicsContext gc = getGC();
        //gc.drawImage(img, x, y, w, h);
    }

    private GraphicsContext getGC() {
        return canvas.getGraphicsContext2D();
    }
}
