package model.lane;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.obstacle.ObstacleType;
import model.world.World;

/**
 * This class is a specialization of class AbstractLaneWithMod.
 * This class represents lanes that have obstacles.
 */
public class LaneWithObstacles extends AbstractLane {

    private final Set<Double> obstacleSet;
    private double speed;
    private final ObstacleType obstacleType;

    /**
     * Constructor.
     * @param obstacleType is the type of obstacles in the lane
     * @param obstacleSet lane will have.
     * @param speed lane will have.
     * @param type of lane.
     */
    public LaneWithObstacles(final ObstacleType obstacleType, final Set<Double> obstacleSet, final int speed, final LaneType type) {
        super(type);
        this.obstacleSet = obstacleSet;
        this.speed = speed;
        this.obstacleType = obstacleType;
    }

    /**
     *
     */
    @Override
    public void update() {
        this.obstacleSet.forEach(o -> {
            if (o > (World.RIGHT_LIMIT + this.obstacleType.getWidth() / 2 + this.obstacleType.getReplaceConst()) && speed > 0) {
                o = World.LEFT_LIMIT - this.obstacleType.getWidth() / 2;
            } else if (o < (World.LEFT_LIMIT - this.obstacleType.getWidth() / 2 - this.obstacleType.getReplaceConst()) && speed < 0) {
                o = World.RIGHT_LIMIT + this.obstacleType.getWidth() / 2;
            } else {
                o += speed;
            }
        });
    }

    /**
     * @return defensive copy of obstacles set.
     */
    @Override
    public Optional<Set<Double>> getObstacle() {
        return Optional.of(new HashSet<>(this.obstacleSet));
    }

    /**
     * 
     */
    @Override
    public double getSpeed() {
        return this.speed;
    }

    /**
     * 
     */
    @Override
    public void setSpeed(final int speed) {
        this.speed = speed;
    }

    /**
     * 
     */
    @Override
    public Optional<ObstacleType> getObstacleType() {
        return Optional.of(this.obstacleType);
    }

}
