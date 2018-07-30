package model.lane;

import java.util.LinkedList;
import java.util.List;

import model.obstacle.Obstacle;
import model.world.World;

/**
 * This class is a specialisation of class AbstractLaneWithMod.
 * This class represents lanes that have obstacles.
 */
public class LaneWithObstacles extends AbstractLane {

    private final List<Obstacle> obstacleSet;
    private double speed;

    /**
     * Constructor.
     * @param obstacleSet lane will have.
     * @param speed lane will have.
     * @param type of lane.
     */
    public LaneWithObstacles(final List<Obstacle> obstacleSet, final int speed, final LaneType type) {
        super(type);
        this.obstacleSet = obstacleSet;
        this.speed = speed;
    }

    /**
     *
     */
    @Override
    public void update() {
        this.obstacleSet.forEach(o -> {
            if (o.getCenter() > (World.RIGHT_LIMIT + o.getObstacleType().getWidth() / 2 + o.getObstacleType().getReplaceConst()) && speed > 0) {
                o.setCenter(World.LEFT_LIMIT - o.getObstacleType().getWidth() / 2);
            } else if (o.getCenter() < (World.LEFT_LIMIT - o.getObstacleType().getWidth() / 2 - o.getObstacleType().getReplaceConst()) && speed < 0) {
                o.setCenter(World.RIGHT_LIMIT + o.getObstacleType().getWidth() / 2);
            } else {
                o.setCenter(o.getCenter() + this.speed);
            }
        });
    }

    /**
     * @return defensive copy of obstacles set.
     */
    @Override
    public List<Obstacle> getObstacle() {
        return new LinkedList<>(this.obstacleSet);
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
    public void setSpeed(final double speed) {
        this.speed = speed;
    }

}
