package model.lane;

import java.util.HashSet;
import java.util.Set;

import model.obstacle.Obstacle;

/**
 * This is a Lane template class that can handle Mod.
 */
public abstract class AbstractLaneWithMod implements Lane {

    private final Set<Mod> mods;

    /**
     * 
     */
    protected AbstractLaneWithMod() {
        this.mods = new HashSet<>();
    }

    public abstract void update();

    public abstract LaneType getType();

    public abstract Set<Obstacle> getObstacle();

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
