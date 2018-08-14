package model;

import controller.GameDifficult;

/**
 * public interface for game logic class.
 */
public interface GameLogic {
    /**
     * updates all game objects, to be called every frame in gameloop.
     */
    void update();
    /**
     * check if a collision happened in a frame. 
     */
    void checkCollision();
    /**
     * get the user input.
     */
    void registerInput();
    /**
     * set the game to the next level if the current one is completed.
     */
    void advanceLevel();
    /**
     * set difficult for world building.
     * @param d difficult
     */
    void setDifficult(GameDifficult d);

}
