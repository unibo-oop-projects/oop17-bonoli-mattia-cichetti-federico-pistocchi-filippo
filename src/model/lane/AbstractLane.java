package model.lane;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import model.mod.Mod;
import model.obstacle.Obstacle;

/**
 * This class is a template that can handle Mods.
 */
public abstract class AbstractLane implements Lane {

    private final Set<Mod> mods;
    private final LaneType laneType;

    /**
     * @param laneType is the type of the lane.
     */
    protected AbstractLane(final LaneType laneType) {
        this.mods = new HashSet<>();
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

    /**
     * @return defensive copy of mods in the lane.
     */
    public final Set<Mod> getMod() {
        return new HashSet<>(this.mods);
    }

    /**
     * @param mod to add.
     */
    public void attachMod(final Mod mod) {
        this.mods.add(mod);
    }

    /**
     * @param mod to be removed.
     */
    public void detachMod(final Mod mod) {
        this.mods.remove(mod);
    }

}
