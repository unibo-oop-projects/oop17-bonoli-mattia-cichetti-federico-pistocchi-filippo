/**
 * 
 */
package model.frog;

import model.lane.LaneType;
import model.obstacle.GameObject;
import model.obstacle.GameObjectBoundingBox;
import model.obstacle.ObstacleBaseType;
import model.world.World;

/**
 * 
 */
public class Frog extends GameObjDecorator {

    private World world;

    /**
     * @param world The world the frog is in
     * @param occupiedLane the lane the frog is in
     * @param speed the speed the frog has
     * @param gameObject the gameObjec use as a base to create the frog, the object MUST have FROG type
     */
    public Frog(final World world, final int occupiedLane, final double speed, final GameObject gameObject) {
        super(occupiedLane, speed, gameObject);
        if (gameObject.getBaseType() != ObstacleBaseType.FROG) {
            throw new IllegalArgumentException("Frog cannot be created with a type different from FROG");
        }
        this.world = world;
    }

    /**
     * Set the current speed of the frog according to the lane it is in.
     */
    public final void updateSpeed() {
        if (world.getLane().get(getOccupiedLane()).getLaneType() == LaneType.RIVER) {
            super.setSpeed(world.getLane().get(getOccupiedLane()).getSpeed());
        } else {
            super.setSpeed(0.0);
        }
    }

    /**
     * Move to desired location.
     * @param lane The lane the frog should be moved to 
     * @param center The new center the frog should have
     */
    public final void moveTo(final int lane, final double center) {
        super.setOccupiedLane(lane);
        super.setCenter(center);
    }

    /**
     * @return returns true if the lane the frog is in is a den lane
     */
    public final boolean denReached() {
        return (world.getLane().size() <= super.getOccupiedLane());
    }

    @Override
    public GameObjectBoundingBox getBoundingBox() {
        // TODO either implement this, leave it empty or change GameObject Interface
        return null;
    }
}
