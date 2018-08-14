package model;

import controller.GameDifficult;
import model.world.World;

/**
 * factory responsible for world building.
 */
public interface WorldCreator {
    /**
     * create a new world based on setted parameters.
     * @return new world.
     */
    World createWorld();
    /**
     * set difficult, for multiplier.
     * @param d difficult
     */
    void setDifficult(GameDifficult d);
    /**
     * set the fps displayed.
     * @param fps to be used in speed calculation.
     */
    void setFPS(int fps);
 
}
