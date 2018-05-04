package model.obstacle;

/**
 *
 */
public class ObstacleImpl implements Obstacle {

    private int center;
    private final ObstacleType type;

    /**
     * 
     * @param center the center of obstacle.
     * @param type the type of obstacle.
     */
    public ObstacleImpl(final int center, final ObstacleType type) {
        this.center = center;
        this.type = type;
    }

    /**
     * 
     */
    @Override
    public void shift(final int speed) {
        this.center += speed;
        //missing
    }

    /**
     * 
     */
    @Override
    public ObstacleType getType() {
        return this.type;
    }

    /**
     * 
     */
    @Override
    public int getCenter() {
        return this.center;
    }

}
