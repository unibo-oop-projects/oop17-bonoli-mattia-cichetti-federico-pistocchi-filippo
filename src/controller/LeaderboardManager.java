package controller;

import java.util.List;

import utilities.Pair;

/**
 * LeaderboardManager interface.
 */
interface LeaderboardManager {
    /**
     * retrieve the score list.
     * @return score list unmodifiable.
     */
    List<Pair<String, Integer>> getScoreList();

    void addScore(Pair<String, Integer> score);

    void resetAllScore();

    void updateFile();
}
