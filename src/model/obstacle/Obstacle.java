package model.obstacle;

/**
<<<<<<< HEAD
 * This interface represents obstacle moving in lanes.
=======
 * This interfaces represents each objects moving in lanes.
 *
>>>>>>> MERGING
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
     * @return the width of the obstacle.
     */
    double getWidth();

    /**
     * 
     * @return the base type of the obstacle.
     */
    ObstacleBaseType getBaseType();

    /**
     * 
     * @return the path of the sprite.
     */
    String getTextureLocation();

}
