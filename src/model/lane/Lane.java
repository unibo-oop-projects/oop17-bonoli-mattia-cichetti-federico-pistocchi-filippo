package model.lane;

import java.util.Set;

import model.obstacle.Obstacle;

/**
 * Lane interface represents the concept of lane in Frogger.
 * A lane can has obstacles that moves with a given speed and also mod.
 * Lane has also a type.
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
     * @return the set of obstacles in the lane.
     */
    Set<Obstacle> getObstacle();  // potrei mettere optional

//    /**
//     * @return a set containing mod in the lane.
//     */
//    Set<Mod> getMod();
//
//    /**
//     * Allows to add a mid in the lane.
//     * @param mod the mod to add.
//     */
//    void attachMod(final Mod mod);
//
//    /**
//     * Allows to remove a given mod in the lane.
//     * @param mod the mod to remove.
//     */
//    void detachMod(final Mod mod);

}
