package model.obstacle;

/**
 * ObstacleType represents what the object is.
 * The first parameter is the width of the obstacle
 * The second parameter is a constant for replacing the object at the beginning of the lane when it goes out.
 * The third parameter is the distance within obstacles in the same lane.
 * The fourth parameter is the actual type of the obstacle.
*/

//Cicco pensa: hummmmm tutti sti numeri, che brutto

public enum ObstacleType {

    /**
     *
     */
    TRUCK(101, 1, 30, ObstacleBaseType.VEHICLE, 3),

    /**
     *
     */
    PURPLE_CAR(5, 1, 3, ObstacleBaseType.VEHICLE, 4),

    /**
     *
     */
    RACE_CAR(75, 1, 30, ObstacleBaseType.VEHICLE, 4),

    /**
     *
     */
    WHITE_CAR(75, 1, 30, ObstacleBaseType.VEHICLE, 4),


    /**
     *
     */
    BIG_LOG(501, 1, 30, ObstacleBaseType.LOG, 1),

    /**
     *
     */
    MEDIUM_LOG(301, 1, 30, ObstacleBaseType.LOG, 2),

    /**
     *
     */
    SMALL_LOG(201, 1, 30, ObstacleBaseType.LOG, 4),

    /**
     * 
     */
    TURTLE_SET_OF_2(60, 0, 100, ObstacleBaseType.TURTLE, 5),

    /**
     * 
     */
    TURTLE_SET_OF_3(90, 0, 100, ObstacleBaseType.TURTLE, 4);

    private final int width;
    private final int replaceConst;
    private final int distance;
    private final ObstacleBaseType baseType;
    private final int maxPerLane;

    ObstacleType(final int width, final int replaceConst, final int distance, final ObstacleBaseType baseType, final int maxPerLane) {
        this.width = width;
        this.replaceConst = replaceConst;
        this.distance = distance;
        this.baseType = baseType;
        this.maxPerLane = maxPerLane;
    }

    /**
     * @return the width of the obstacle.
     */
    public int getWidth() {
        return this.width;
    }

    /**
     *
     * @return the constant to replace the object at the beginning of the lane when it goes out.
     */
    public int getReplaceConst() {
        return this.replaceConst;
    }

    /**
     *
     * @return the distance the distance with obstacles of the same type.
     */
    public int getDistance() {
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

}
