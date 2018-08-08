package model.obstacle;

import java.util.HashMap;
import java.util.Map;

import model.world.World;

/**
 * 
 *
 */
public class CommonObstaclePostionStrategy implements CentersIterator {

    private static final Map<ObstacleType, Double> DISTANCES = new HashMap<>();

    private final ObstacleType obstacleType;
    private double numberOfObstacleCreated;
    private double nextCenter;

    /**
     * 
     * @param obstacleType is the type of the obstacle.
     */
    public CommonObstaclePostionStrategy(final ObstacleType obstacleType) {

        this.DISTANCES.put(ObstacleType.TRUCK, 26.0);
        this.DISTANCES.put(ObstacleType.PURPLE_CAR, 20.0);
        this.DISTANCES.put(ObstacleType.RACE_CAR, 10.0);
        this.DISTANCES.put(ObstacleType.YELLOW_CAR, 27.0);
        this.DISTANCES.put(ObstacleType.WHITE_CAR, 25.0);
        this.DISTANCES.put(ObstacleType.BIG_LOG, 5.0);
        this.DISTANCES.put(ObstacleType.MEDIUM_LOG, 12.0);
        this.DISTANCES.put(ObstacleType.SMALL_LOG, 16.0);
        this.DISTANCES.put(ObstacleType.TURTLE, 1.5);

        this.obstacleType = obstacleType;
        this.numberOfObstacleCreated = 0;
        this.calculateNext();
    }

    /**
     * 
     */
    @Override
    public boolean hasNext() {
        return this.nextCenter < World.RIGHT_LIMIT;
    }

    /**
     * 
     */
    @Override
    public Double next() {
        if (!this.hasNext()) {
            throw new UnsupportedOperationException();
        }
        final double tmp = nextCenter;
        this.calculateNext();
        return tmp;
    }

    private void calculateNext() {
        this.nextCenter = this.obstacleType.getWidth() / 2 + (this.numberOfObstacleCreated * this.obstacleType.getWidth()) + (this.numberOfObstacleCreated * this.obstacleType.getDistance());
        this.numberOfObstacleCreated++;
    }

}
