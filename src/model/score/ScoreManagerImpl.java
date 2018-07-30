package model.score;

import java.util.Observable;

import utilities.Pair;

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
    public void update(final Observable o, final Object arg) {

        final Pair<Integer, FrogState> message = (Pair<Integer, FrogState>) arg;

        switch (message.getY()) {
        case DEATH:
            this.laneReached = 0;
            this.score += POINT_PER_DEATH;
            break;

        case DEN_REACHED:
            this.laneReached = 0;
            this.score += POINT_PER_DEN;
            break;

        case MOVEMENT_SCUCCES:
            if (laneReached <= message.getX()) {
                this.score += ScoreManagerImpl.POINT_PER_LANE;
                this.laneReached++;
            }
            break;

        default:
            break;
        }

//        if (ScoreManagerImpl.WORLD_SIZE == (int) arg) {
//            this.laneReached = 0;
//            this.score += ScoreManagerImpl.POINT_PER_DEN;
//        }
//        if (laneReached <= (int) arg) {
//            this.score += ScoreManagerImpl.POINT_PER_LANE;
//            this.laneReached++;
//        }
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

}
