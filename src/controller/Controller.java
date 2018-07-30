package controller;

import utilities.Pair;

/**
 * public interface for controller.
 */
public interface Controller {
    /**
     * start the game loop.
     */
    void startGame();

    /**
     * stop the game loop.
     */
    void stopGame();

    /**
     * pause game loop.
     */
    void pauseGame();

    /**
     * uses leaderboard manager object.
     * @return list of the scores.
     */
    Pair<String, Integer> getScoreList();

}
