package controller;

import model.GameLogic;
import model.mod.ModObstacle;
import utilities.GameObserver;

/**
 * A ModManager is used to keep Mods in execution for long periods of time.
 */
public interface ModManager {

    /**
     * This method adds a Mod to the current Set of active Mods.
     * @param m The mod to be activated.
     */
    void activateMod(ModObstacle m);

    /**
     * Tick is called once per GameLoop cycle and decreases the time-to-live of each active Mod.
     */
    void tick();

    /**
     * Setter for the world.
     * @param g The GameLogic to set on this ModManager
     */
    void setGameLogic(GameLogic g);

    /**
     * Sets a new mod creation delay time.
     * @param newModDelay The new delay time for spawning mods.
     */
    void setModDelay(int newModDelay);
}
