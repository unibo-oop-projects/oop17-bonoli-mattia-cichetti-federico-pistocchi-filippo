package view;

import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.StackPane;
import javafx.util.Callback;

/**
 * 
 */
public class LaneCellFactory implements Callback<ListView<StackPane>, ListCell<StackPane>> {

    @Override
    public final ListCell<StackPane> call(final ListView<StackPane> listView) {
        return new LaneCell();
    }
}
