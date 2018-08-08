package model.obstacle;

import java.util.LinkedList;
import java.util.List;

/**
 * ObstacleType represents what the object is.
 * The first parameter is the width of the obstacle
 * The second parameter is a constant for replacing the object at the beginning of the lane when it goes out.
 * The third parameter is the distance within obstacles in the same lane.
 * The fourth parameter is the actual type of the obstacle.
*/

public enum ObstacleType {

    /**
     *
     */
    TRUCK(12.3, 26, ObstacleBaseType.VEHICLE, 3, "res/img/obstacles/car/car_l.png"),

    /**
     *
     */
    PURPLE_CAR(7.3, 20, ObstacleBaseType.VEHICLE, 4, "res/img/obstacles/car/car_s.png"),

    /**
     *
     */
    RACE_CAR(7.3, 10, ObstacleBaseType.VEHICLE, 4, "res/img/obstacles/car/car_m3.png"),

    /**
     * 
     */
    YELLOW_CAR(7.3, 27, ObstacleBaseType.VEHICLE, 4, "res/img/obstacles/car/car_m.png"),

    /**
     *
     */
    WHITE_CAR(6.4, 25, ObstacleBaseType.VEHICLE, 4, "res/img/obstacles/car/car_m2.png"),

    /**
     *
     */
    BIG_LOG(40.9, 5, ObstacleBaseType.LOG, 2, "res/img/obstacles/log/log_l.png"),

    /**
     *
     */
    MEDIUM_LOG(26.4, 12, ObstacleBaseType.LOG, 2, "res/img/obstacles/log/log_m.png"),

    /**
     *
     */
    SMALL_LOG(19.1, 16, ObstacleBaseType.LOG, 3, "res/img/obstacles/log/log_s.png"),

    /**
     * 
     */
    TURTLE(6.36, 1.5, ObstacleBaseType.TURTLE, 1, "res/img/turtle/turtle.png");

    private final double width;
    private final double distance;
    private final ObstacleBaseType baseType;
    private final int maxPerLane;
    private final String textureLocation;

    ObstacleType(final double width, final double distance, final ObstacleBaseType baseType, final int maxPerLane, final String texture) {
        this.width = width;
        this.distance = distance;
        this.baseType = baseType;
        this.maxPerLane = maxPerLane;
        this.textureLocation = texture;
    }

    /**
     * @return the width of the obstacle.
     */
    public double getWidth() {
        return this.width;
    }

    /**
     *
     * @return the distance the distance with obstacles of the same type.
     */
    public double getDistance() {
        return this.distance;
    }

    /**
     *
     * @return the baseType effective type of the obstacle.
     */
    public ObstacleBaseType getBaseType() {
        return this.baseType;
    }

    /**
     * 
     * @return the maximum number of that kind of obstacle in a lane.
     */
    public int getMaxPerLane() {
        return this.maxPerLane;
    }

    /**
     * 
     * 
     * @return the location of this obstacle's texture.
     */
    public String getTextureLocation() {
        return this.textureLocation;
    }

}
