package model.mod;

import java.util.Set;

import model.lane.AbstractLaneDecorator;
import model.lane.Lane;
import model.obstacle.Obstacle;

/**
 * ModdedLane is a decorator for Lanes. In the default case, it can both decorate
 * SafeLane and LaneWithObstacles. It has a set of ModEntity and methods
 * to add and remove ModEntities to the lane. This could not be implemented
 * in a normal lane, because all Obstacles are there from the start, while
 * dynamic changes are required for Mods. 
 */
public class ModdedLane extends AbstractLaneDecorator {

    private boolean isModPresent;
    private Set<Obstacle> mods;

    /**
     * Default constructor for the ModdedLane.
     * @param lane The decorated lane
     */
    public ModdedLane(final Lane lane) {
        super(lane);
        this.isModPresent = false;
    }

    /**
     * Adds a ModEntity to the lane. No more than one mod per lane.
     * @param m The ModEntity to add.
     * @throws ModAlreadyPresentException 
     */
    public void addMod(final ModEntity m) throws ModAlreadyPresentException {
        if (!isModPresent) {
            this.mods.add(m);
            this.isModPresent = true;
        } else {
            throw new ModAlreadyPresentException();
        }
    }

    /**
     * Removes a ModEntity from the lane.
     * @param m The ModEntity to remove.
     */
    public void removeMod(final ModEntity m) {
        if (isModPresent) {
            this.mods.remove(m);
            this.isModPresent = false;
        } else {
            throw new IllegalStateException();
        }
    }

}
