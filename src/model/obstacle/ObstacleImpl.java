package model.obstacle;

/**
 *
 */
public class ObstacleImpl implements Obstacle {

    private double center;
    private final ObstacleType type;

    /**
     * 
     * @param center of the obstacle.
     * @param type of the obstacle.
     */
    public ObstacleImpl(final double center, final ObstacleType type) {
        this.center = center;
        this.type = type;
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
    public ObstacleType getType() {
        return this.type;
    }

}
