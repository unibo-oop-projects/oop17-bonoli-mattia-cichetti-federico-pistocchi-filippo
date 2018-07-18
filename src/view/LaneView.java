package view;

import java.util.List;

/**
 * LaneView is the graphical representation of a lane. Obstacles (and optionally the Frog) are drawn
 * upon each lane and updated constantly through the GameLoop.
 */
public interface LaneView {

    /**
     *  This method draws the correct entities in the correct position upon the lane.
     *  @param entities A list of positions
     */
    void drawEntities(List<Double> entities);
}
