package model.score;

/**
 * This interface manages score.
 */
public interface ScoreManager {

    /**
     * @return the actual score.
     */
    long getScore();

    /**
     * @param score to add.
     */
    void addScore(long score);

    /**
     * 
     * @param lane where frog is.
     */
    void frogMovedSuccesfully(int lane);

    /**
     * 
     */
    void frogDies();

}
