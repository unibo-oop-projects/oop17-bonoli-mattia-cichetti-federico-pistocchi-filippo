package model.obstacle;

/**
 * Represents the generic type of an obstacle.
 */
public enum ObstacleBaseType {

    /**
     * VEHICLE is the base type of obstacles moving in the street.
     */
    VEHICLE,

    /**
     * LOG is the base type of obstacles moving in the river.
     */
    LOG,

    /**
     * TURTLE moves only in the river, turtles can go up and down in the water.
     */
    TURTLE,

    /**
     * MOD is the base type for all mods. Mods do not move.
     */
    MOD;
}
