package model.lane;

import java.util.List;

import model.obstacle.Obstacle;

/**
 * This class is a template that can handle Mods.
 */
public abstract class AbstractLane implements Lane {

    private final LaneType laneType;

    /**
     * @param laneType is the type of the lane.
     */
    protected AbstractLane(final LaneType laneType) {
        this.laneType = laneType;
    }

    @Override
    public abstract void update();

    @Override
    public abstract List<Obstacle> getObstacle();

    @Override
    public abstract double getSpeed();

    @Override
    public abstract void setSpeed(double newSpeed);

    /**
     * @return the type of the lane.
     */
    public LaneType getLaneType() {
        return this.laneType;
    }

}
