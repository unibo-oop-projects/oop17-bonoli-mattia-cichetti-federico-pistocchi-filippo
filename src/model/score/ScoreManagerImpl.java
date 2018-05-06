package model.score;

import java.util.Observable;

/**
 * 
 */
public class ScoreManagerImpl implements ScoreManager {

    private static final int WORLD_SIZE = 12; //da scrivere in una classe a parte

    private static final int POINT_PER_LANE = 20;
    private static final int POINT_PER_DEN = 200;

    private int score; //can be long
    private int laneReached;

    /**
     * 
     */
    public ScoreManagerImpl() {
        this.score = 0;
        this.laneReached = 0;
    }

    /**
     * 
     */
    @Override
    public void update(final Observable o, final Object arg) {
        if (ScoreManagerImpl.WORLD_SIZE == (int) arg) {
            this.laneReached = 0;
            this.score += ScoreManagerImpl.POINT_PER_DEN;
        }
        if (laneReached <= (int) arg) {
            this.score += ScoreManagerImpl.POINT_PER_LANE;
            this.laneReached++;
        }
    }

    /**
     * 
     */
    @Override
    public int getScore() {
        return this.score;
    }

    /**
     * 
     */
    @Override
    public void addScore(final int score) {
        this.score += score;
    }

}
