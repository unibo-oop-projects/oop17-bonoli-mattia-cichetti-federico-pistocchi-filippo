package view;

import java.util.List;

import javafx.scene.Parent;
import model.lane.LaneType;
/**
 * template class for game scene.
 */
public abstract class AbstractGameScene extends AbstractScene {

    public AbstractGameScene(Parent root, double width, double height) {
        super(root, width, height);
    }

    /**
     * empty implementation.
     */
    public void initialize() {    }

    /**
     * scene initialization with arguments.
     * @param lanes The list of lanes to draw.
     * @param dens The list of den positions to draw on the last lane.
     */
    public abstract void initialize(List<LaneType> lanes, List<Integer> dens);

}
