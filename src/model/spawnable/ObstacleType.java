package model.spawnable;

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
    TRUCK(101, 1, 30, ObstacleBaseType.VEHICLE),

    /**
     *
     */
    PURPLE_CAR(5, 1, 3, ObstacleBaseType.VEHICLE),

    /**
     *
     */
    RACE_CAR(75, 1, 30, ObstacleBaseType.VEHICLE),

    /**
     *
     */
    WHITE_CAR(75, 1, 30, ObstacleBaseType.VEHICLE),


    /**
     *
     */
    BIG_LOG(501, 1, 30, ObstacleBaseType.LOG),

    /**
     *
     */
    MEDIUM_LOG(301, 1, 30, ObstacleBaseType.LOG),

    /**
     *
     */
    SMALL_LOG(201, 1, 30, ObstacleBaseType.LOG);

    private final int width;
    private final int replaceConst;
    private final int distance;
    private final ObstacleBaseType baseType;

/*mi ha fatto togliere private*/
    ObstacleType(final int width, final int replaceConst, final int distance, final ObstacleBaseType baseType) {
        this.width = width;
        this.replaceConst = replaceConst;
        this.distance = distance;
        this.baseType = baseType;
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
            return baseType;
    }

}
