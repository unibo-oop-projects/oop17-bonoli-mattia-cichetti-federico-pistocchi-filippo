package view;

import java.util.List;

/**
 * LaneView is the graphical representation of a lane. Obstacles (and optionally the Frog) are drawn
 * upon each lane and updated constantly through the GameLoop.
 */
public interface LaneView {

    /**
     *  This method draws the correct entities in the correct position upon the lane. It does not draw
     *  the frog, as it might not be on the lane currently.
     *  @param entities A list of positions
     */
    void drawEntities(List<Double> entities);

    /**
     * Draws the frog in this lane at the specified position. It's only called if the frog is on this lane.
     * It's always called after the drawEntities method so no preparation is needed.
     * @param position The current position of the frog in the lane.
     */
    void drawFrog(Double position);

    //create interface moddedLaneView to handle mods? Impl impements both of them?
}
