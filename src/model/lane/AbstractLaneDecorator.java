package model.lane;

import java.util.List;

import model.obstacle.Obstacle;

/**
 * Abstract class for any future decorator (like ModdedLane).
 */
public abstract class AbstractLaneDecorator implements Lane {

    /**
     * The original lane to decorate.
     */
    private Lane lane;

    /**
     * Basically a setter for the decorated lane.
     * @param lane The lane to apply the decorator on
     */
    public AbstractLaneDecorator(final Lane lane) {
        this.lane = lane;
    }

    /**/
    @Override
    public void update() {
        this.lane.update();
    }

    /**/
    @Override
    public LaneType getLaneType() {
        return this.lane.getLaneType();
    }

    /**/
    @Override
    public List<Obstacle> getObstacle() {
        return this.lane.getObstacle();
    }

    /**/
    @Override
    public double getSpeed() {
        return this.lane.getSpeed();
    }

    /**/
    @Override
    public void setSpeed(final double speed) {
        this.lane.setSpeed(speed);
    }

    /**
     * This method is used so that the decorated lane can remain private. 
     * It's a simple getter.
     * @return The decorated lane
     */
    protected Lane getLane() {
        return this.lane;
    }

}
