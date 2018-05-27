package model.turtle;

import model.obstacle.Obstacle;

/**
 * This class manages turtles.
 */
public interface TurtleManager extends Runnable {

    /**
     * 
     * @param obstacle given.
     * @return the level of the turtle given.
     */
    TurtleState getTurtleState(Obstacle obstacle);

    /**
     * Stops TurtleManager routine.
     */
    void stop();

}
