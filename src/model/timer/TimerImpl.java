package model.timer;

/**
 *
 */
public class TimerImpl implements Timer {

    private static final long MILLISECONDS = 40000;
    private long remainingMilliseconds;

    /**
     * 
     */
    public TimerImpl() {
        this.remainingMilliseconds = MILLISECONDS;
    }

    /**
     * 
     */
    @Override
    public long getRemainingMilliseconds() {
        return this.remainingMilliseconds;
    }

    /**
     * 
     */
    @Override
    public void decreaseElapsed(final long timeElapsed) {
        this.remainingMilliseconds -= timeElapsed;
    }

    /**
     * 
     */
    @Override
    public boolean timeIsUp() {
        return this.remainingMilliseconds <= 0;
    }

}
