/**
 * 
 */
package model.frog;

import model.obstacle.GameObject;
import model.world.*;
import model.lane.*;

public class Frog extends GameObjDecorator {
    
    private LaneType laneType;
    private World world;
    /**
     * @param occupiedLane
     * @param speed
     * @param center
     * @param gameObject
     */
    public Frog(World world, int occupiedLane, double speed, double center, GameObject gameObject) {
        super(occupiedLane, speed, center, gameObject);
        this.world = world;
    }

    public void updateSpeed() {
        if (world.getLane().get(getOccupiedLane()).getLaneType() == LaneType.RIVER) {
            super.setSpeed(world.getLane().get(getOccupiedLane()).getSpeed());
        } else {
            super.setSpeed(0.0);
        }
    }

    public void moveTo(int lane, double center) {
        super.setOccupiedLane(lane);
        super.setCenter(center);
    }
    
    public boolean denReached() {
        return (world.getLane().get(getOccupiedLane()).getLaneType() == LaneType.RIVER);
    }
}
