package model.lane;

/**
 * LaneType is the type of the lane.
 */
public enum LaneType {

    /**
     * That's a lane where there's no obstacle.
     */
    SAFE,

    /**
     * That's a lane where there are only vehicles.
     */
    STREET,

    /**
     * That's a lane where there are only Logs.
     */
    RIVER;

}
