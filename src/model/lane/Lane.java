package model.lane;

import java.util.Optional;
import java.util.Set;

import model.mod.Mod;
import model.obstacle.Obstacle;

/**
 * Lane interface represents the concept of a lane in the game world.
 * A lane can have obstacles that move at a given speed and mods which do not move but
 * can change parameters of the game itself.
 * There are also different lane types (street lanes or river lanes for example).
 */
public interface Lane {

    /**
     * Move obstacles.
     */
    void update();

    /**
     * @return The type of the lane.
     */
    LaneType getType();

    /**
     * @return the set of obstacles present in the lane.
     */
    Optional<Set<Obstacle>> getObstacle();  // potrei mettere optional

    /**
     * @return a set containing the mods that are present the lane.
     */
    Set<Mod> getMod();

    /**
     * Adds a mod in the lane.
     * @param mod the mod to add.
     */
    void attachMod(Mod mod);

    /**
     * Removes a given mod in the lane.
     * @param mod the mod to remove.
     */
    void detachMod(Mod mod);

    /**
     * @return the speed of obstacles in the lane. 
     */
    int getSpeed();

    /**
     * Sets the speed of obstacles in the lane.
     * @param speed is the new speed.
     */
    void setSpeed(int speed);

}
