package model.lane;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.mod.Mod;
import model.obstacle.Obstacle;

/**
 * This class is a template that can handle Mods.
 */
public abstract class AbstractLaneWithMod implements Lane {

    private final Set<Mod> mods;

    /**
     *
     */
    protected AbstractLaneWithMod() {
        this.mods = new HashSet<>();
    }

    @Override
    public abstract void update();

    @Override
    public abstract LaneType getType();

    @Override
    public abstract Optional<Set<Obstacle>> getObstacle();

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
