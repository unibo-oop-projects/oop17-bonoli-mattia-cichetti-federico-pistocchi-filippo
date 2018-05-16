package model.spawnable;

/**
 * A generic obstacle represents something that moves into a lane with a speed and direction given by the lane.
 * An obstacle has center and a type.
 */
public interface Spawnable {

    /**
     * Moves the obstacle at the given speed.
     * @param speed speed of the movement, if positive obstacle moves right, if negative obstacle moves left.
     */
    void shift(int speed);

    /**
     * @return the type of the object.
     */
    ObstacleType getType();

    /**
     * @return the center of the obstacle.
     */
    int getCenter();

}
