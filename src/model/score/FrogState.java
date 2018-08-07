package model.score;

/**
 * This Enumeration is used by Score manager Observer to understand the the state of frog.
 */
public enum FrogState {

    /**
     * This type of state indicates that frog died.
     */
    DEATH,

    /**
     * This type of state indicates that frog reaches den.
     */
    DEN_REACHED,

    /**
     * This type of state indicates that frog is alive.
     */
    MOVEMENT_SCUCCES;

}
