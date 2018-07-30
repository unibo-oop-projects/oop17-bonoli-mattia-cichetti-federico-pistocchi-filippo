package model.score;

import java.util.Observer;

/**
 * This interface manages score.
 */
public interface ScoreManager extends Observer {

    /**
     * @return the actual score.
     */
    long getScore();

    /**
     * @param score to add.
     */
    void addScore(long score);

}
