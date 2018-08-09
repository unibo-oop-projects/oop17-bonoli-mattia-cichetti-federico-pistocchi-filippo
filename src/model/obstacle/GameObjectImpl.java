package model.obstacle;

/**
 *
 */
public final class GameObjectImpl implements GameObject { // NOPMD

    /* 
     * Suppressed warning "Class cannot be instantiated and does not provide any static methods or fields"
     * This is not correct because there's a public constructor so class can be instantiated.
     */

    /**
     * ObstacleType represents what the object is.
     * The first parameter is the width of the obstacle
     * The second parameter is a constant for replacing the object at the beginning of the lane when it goes out.
     * The third parameter is the distance within obstacles in the same lane.
     * The fourth parameter is the actual type of the obstacle.
    */

    public enum GameObjectType {

        /**
         *
         */
        TRUCK(12.0, ObstacleBaseType.VEHICLE, "res/img/obstacles/car/car_l.png"),

        /**
         *
         */
        PURPLE_CAR(7.0, ObstacleBaseType.VEHICLE, "res/img/obstacles/car/car_s.png"),

        /**
         *
         */
        RACE_CAR(7.0, ObstacleBaseType.VEHICLE, "res/img/obstacles/car/car_m3.png"),

        /**
         * 
         */
        YELLOW_CAR(7.0, ObstacleBaseType.VEHICLE, "res/img/obstacles/car/car_m.png"),

        /**
         *
         */
        WHITE_CAR(6.0, ObstacleBaseType.VEHICLE, "res/img/obstacles/car/car_m2.png"),

        /**
         *
         */
        BIG_LOG(40.0, ObstacleBaseType.LOG, "res/img/obstacles/log/log_l.png"),

        /**
         *
         */
        MEDIUM_LOG(26.0, ObstacleBaseType.LOG, "res/img/obstacles/log/log_m.png"),

        /**
         *
         */
        SMALL_LOG(19.0, ObstacleBaseType.LOG, "res/img/obstacles/log/log_s.png"),

        /**
         * 
         */
        TURTLE(6.0, ObstacleBaseType.TURTLE, "res/img/turtle/turtle.png");

        private final double width;
        private final ObstacleBaseType baseType;
        private final String textureLocation;

        GameObjectType(final double width, final ObstacleBaseType baseType, final String texture) {
            this.width = width;
            this.baseType = baseType;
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
         * @return the baseType effective type of the obstacle.
         */
        public ObstacleBaseType getBaseType() {
            return this.baseType;
        }

        /**
         * 
         * 
         * @return the location of this obstacle's texture.
         */
        public String getTextureLocation() {
            return this.textureLocation;
        }

        /**
         * 
         * @param center the center of the obstacle to create.
         * @return the new obstacle.
         */
        public GameObject create(final double center) {
            return new GameObjectImpl(center, this);
        }

    }

    private double center;
    private final GameObjectType obstacleType;

    /**
     * 
     * @param center is the center of the obstacle.
     * @param obstacleType is the type of the obstacle.
     */
    private GameObjectImpl(final double center, final GameObjectType obstacleType) {
        this.center = center;
        this.obstacleType = obstacleType;
    }

    /**
     * 
     */
    @Override
    public double getCenter() {
        return this.center;
    }

    /**
     * 
     */
    @Override
    public void setCenter(final double newCenter) {
        this.center = newCenter;
    }

    /**
     * 
     */
    @Override
    public double getWidth() {
        return this.obstacleType.getWidth();
    }

    /**
     * 
     */
    @Override
    public ObstacleBaseType getBaseType() {
        return this.obstacleType.getBaseType();
    }

    /**
     * 
     */
    @Override
    public String getTextureLocation() {
        return obstacleType.getTextureLocation();
    }

}
