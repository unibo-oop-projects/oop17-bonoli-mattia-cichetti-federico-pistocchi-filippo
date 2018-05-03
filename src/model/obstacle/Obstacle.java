package model.obstacle;

/**
 * An obstacle is a stuff that moves into a lane with a speed and direction given by the lane.
 * An obstacle has center and a type.
 */
public interface Obstacle {

    /**
     * Move the obstacle with the given speed.
     * @param speed velocity of the movement, if positive obstacle moves right, if negative obstacle moves left.
     */
    void shift(int speed);

//    /**
//     * @return the type of the object.
//     */
//    ObstacleType getType();

    /**
     * @return the center of the obstacle.
     */
    int getCenter();

}
