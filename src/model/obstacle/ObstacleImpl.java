package model.obstacle;

/**
<<<<<<< HEAD
 * 
=======
 *
>>>>>>> MERGING
 */
public class ObstacleImpl implements Obstacle {

    private double center;
    private final ObstacleType obstacleType;

    /**
     * 
     * @param center is the center of the obstacle.
     * @param obstacleType is the type of the obstacle.
     */
    public ObstacleImpl(final double center, final ObstacleType obstacleType) {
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
