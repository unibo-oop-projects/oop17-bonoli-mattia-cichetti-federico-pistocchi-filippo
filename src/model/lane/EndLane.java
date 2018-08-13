package model.lane;

import java.util.LinkedList;
import java.util.List;

import model.obstacle.GameObject;

/**
 * The last lane of the field.
 * End lane has dens.
 */
public class EndLane extends AbstractLane {

    private final List<GameObject> dens;

    /**
     * 
     */
    public EndLane() {
        super(LaneType.END_LANE);
        this.dens = new LinkedList<>();
    }

    /**
     * 
     */
    @Override
    public void update() {

    }

    /**
     * This method doesn't return a defensive copy as long as you can manipulate the list.
     */
    @Override
    public List<GameObject> getObstacle() {
        return this.dens;
    }

    /**
     * 
     */
    @Override
    public double getSpeed() {
        return 0;
    }

    /**
     * 
     */
    @Override
    public void setSpeed(final double newSpeed) {

    }

}
