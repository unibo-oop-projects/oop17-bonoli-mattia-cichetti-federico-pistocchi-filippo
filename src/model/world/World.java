package model.world;

import java.util.List;

import model.den.Den;
import model.lane.Lane;
import model.turtle.TurtleManager;

/**
 * This interface represents the main game field.
 * It consists of lanes and dens.
 */
public interface World {

    /**
     * The number of lanes in the world.
     */
    int NUMBER_OF_LANE = 12;

    /**
     * The right limit of the field.
     */
    int RIGHT_LIMIT = 1000;

    /**
     * The left limit of the field.
     */
    int LEFT_LIMIT = 0;

    /**
     * @return a list of lane.
     */
    List<Lane> getLane();

    /**
     * @return a list of Den.
     */
    List<Den> getDen();

    /**
     * 
     * @return the TurtleManager.
     */
    TurtleManager geTurtleManager();

}
