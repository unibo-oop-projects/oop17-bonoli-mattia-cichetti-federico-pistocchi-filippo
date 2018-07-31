package model.timer;

/**
 * This interface is used to take time, when time is up, frog lose a life.
 */
public interface Timer {

    /**
     * 
     * @return remaining time in milliseconds.
     */
    long getRemainingMilliseconds();

    /**
     * 
     * @param timeElapsed decrease time remaining with time elapsed.
     */
    void decreaseElapsed(long timeElapsed);

    /**
     * 
     * @return true if time is up.
     */
    boolean timeIsUp();

}
