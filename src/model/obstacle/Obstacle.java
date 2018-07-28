package model.obstacle;

/**
 * This interfaces represents each objects moving in lanes.
 *
 */
public interface Obstacle {

    /**
     * 
     * @return the center of the obstacle.
     */
    double getCenter();

    /**
     * 
     * @param newCenter is the new center of the obstacle.
     */
    void setCenter(double newCenter);

    /**
     * 
     * @return the type of the obstacle.
     */
    ObstacleType getType();

}
