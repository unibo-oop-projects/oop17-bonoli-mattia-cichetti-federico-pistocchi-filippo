package model.lane;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.obstacle.Obstacle;

/**
 * This class is a specialization of class AbstractLaneWithMod.
 * This class represents lanes that have obstacles.
 */
public class LaneWithObstacles extends AbstractLaneWithMod {

    private final Set<Obstacle> obstacleSet;
    private int speed;
    private final LaneType type;

    /**
     * Constructor.
     * @param obstacleSet lane will have.
     * @param speed lane will have.
     * @param type of lane.
     */
    public LaneWithObstacles(final Set<Obstacle> obstacleSet, final int speed, final LaneType type) {
        super();
        this.obstacleSet = obstacleSet;
        this.speed = speed;
        this.type = type;
    }

    /**
     *
     */
    @Override
    public void update() {
        this.obstacleSet.forEach(obstacle -> obstacle.shift(speed));
    }

    /**
     * @return lane type.
     */
    @Override
    public LaneType getType() {
        return this.type;
    }

    /**
     * @return defensive copy of obstacles set.
     */
    @Override
    public Optional<Set<Obstacle>> getObstacle() {
        return Optional.of(new HashSet<>(this.obstacleSet));
    }

    /**
     * 
     */
    @Override
    public int getSpeed() {
        return this.speed;
    }

    /**
     * 
     */
    @Override
    public void setSpeed(final int speed) {
        this.speed = speed;
    }

}
