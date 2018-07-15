package view;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * This class defines a Cell for the ViewList that contains the game.
 */
public class LaneCell extends ListCell<StackPane> {
    /**
     * Cell constructor.
     */
    public LaneCell() {
        setStyle("-fx-padding: 0px;");

        //debugging
        Label index = new Label("This is a Lane");
        index.setStyle("-fx-padding: 10px; -fx-font-size: 1.2em; -fx-font-weight: bold;");
        StackPane.setAlignment(index, Pos.TOP_LEFT);

        Rectangle rect = new Rectangle();
        rect.heightProperty().bind(heightProperty());
        rect.widthProperty().bind(widthProperty());
        rect.setFill(Color.AQUAMARINE);

        StackPane stack = new StackPane(rect, index);
        setGraphic(stack);

        //updating a lane will be done through the updateItem method
    }
}
