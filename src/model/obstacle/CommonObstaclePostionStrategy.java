package model.obstacle;

import java.util.HashMap;
import java.util.Map;

import model.world.World;

/**
 * 
 *
 */
public class CommonObstaclePostionStrategy implements ObstaclePositionsStartegy {

    private static final Map<ObstacleType, Double> DISTANCES = new HashMap<>();

    private final ObstacleType obstacleType;
    private double numberOfObstacleCreated;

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
    }

    /**
     * 
     */
    @Override
    public boolean hasNext() {
        return obstacleType.getWidth() + numberOfObstacleCreated + 1 * obstacleType.getWidth() + numberOfObstacleCreated + 1 * DISTANCES.get(obstacleType) + 1 < World.RIGHT_LIMIT;
    }

    /**
     * 
     */
    @Override
    public Double next() {
        if (!this.hasNext()) {
            throw new UnsupportedOperationException();
        }
        return obstacleType.getWidth() / 2 + numberOfObstacleCreated++ * obstacleType.getWidth() + numberOfObstacleCreated++ * DISTANCES.get(obstacleType) + 1;
    }

}
