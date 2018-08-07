package model.score;

import controller.GameDifficult;
import model.world.World;

/**
 * 
 */
public class ScoreManagerImpl implements ScoreManager {

    private static final int POINT_PER_LANE = 5;
    private static final int POINT_PER_DEN = 50;
    private static final int POINT_PER_DEATH = -40;

    private long score;
    private int laneReached;
    private final int scoreMultiplier;

    /**
     * 
     * @param difficult is the difficult of the game.
     */
    public ScoreManagerImpl(final GameDifficult difficult) {
        this.score = 0;
        this.laneReached = 0;

        switch (difficult) {
        case EASY:
            this.scoreMultiplier = 1;
            break;
        case NORMAL:
            this.scoreMultiplier = 2;
            break;
        case HARD:
            this.scoreMultiplier = 3;
            break;
        default:
            this.scoreMultiplier = 0;
            break;
        }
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
        this.score += score * this.scoreMultiplier;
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
                this.score += ScoreManagerImpl.POINT_PER_LANE * this.scoreMultiplier;
                this.laneReached++;
            }
        }
    }

    /**
     * 
     */
    @Override
    public void frogDies() {
        this.score += ScoreManagerImpl.POINT_PER_DEATH * this.scoreMultiplier;
        this.laneReached = 0;
    }

}
