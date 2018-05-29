package model.turtle;

import model.obstacle.Obstacle;

/**
 * This class manages turtles.
 * A turtle can be flagged, or rather, can be up or under the water.
 */
public interface TurtleManager extends Runnable {

    /**
     * 
     * @param obstacle the obstacle to check.
     * @return true if is a turtle flagged, false if the obstacle is not flagged.
     */
    boolean isTurtleFlagged(Obstacle obstacle);

    /**
     * @return the state of flagged turtles.
     */
    TurtleState getFlaggedTurtleState();

    /**
     * Stops TurtleManager routine.
     */
    void stop();

}
