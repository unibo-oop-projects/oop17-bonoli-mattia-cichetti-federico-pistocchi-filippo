package model.score;

import model.world.World;

/**
 * 
 */
public class ScoreManagerImpl implements ScoreManager {

    private static final int POINT_PER_LANE = 20;
    private static final int POINT_PER_DEN = 200;
    private static final int POINT_PER_DEATH = -100;

    private long score;
    private int laneReached;

    /**
     * 
     */
    // settare in base alla difficoltà
    public ScoreManagerImpl() {
        this.score = 0;
        this.laneReached = 0;
    }



    /**
     * 
     */
    @Override
    public long getScore() {
        return this.score;
    }

    /**
     * 
     */
    @Override
    public void addScore(final long score) {
        this.score += score;
    }

    /**
     * 
     */
    @Override
    public void frogMovedSuccesfully(final int lane) {
        if (World.NUMBER_OF_LANE + 1 == lane) {
            this.laneReached = 0;
            this.score += ScoreManagerImpl.POINT_PER_DEN;
        } else {
            if (laneReached < lane) {
                this.score += ScoreManagerImpl.POINT_PER_LANE;
                this.laneReached++;
            }
        }
    }

    /**
     * 
     */
    @Override
    public void frogDies() {
        this.score += ScoreManagerImpl.POINT_PER_DEATH;
        this.laneReached = 0;
    }

}
