package model.turtle;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import model.obstacle.Obstacle;
import utilities.Pair;

/**
 *
 */
public class TurtleManagerImpl implements TurtleManager {

    private static final List<Pair<TurtleState, Integer>> MY_LEVELS = new LinkedList<>();
    private static final int MILLIS_UP = 4000;
    private static final int MILLIS_CLOSE_TO_GO_DOWN = 2000;
    private static final int MILLIS_DOWN = 2000;

    private boolean loop;
    private final Set<Obstacle> turtleFlagged;
    private TurtleState turtleLevel;

    /**
     * 
     * @param turtleFlagged the flag set.
     */
    public TurtleManagerImpl(final Set<Obstacle> turtleFlagged) {
        MY_LEVELS.add(new Pair<>(TurtleState.UP, MILLIS_UP));
        MY_LEVELS.add(new Pair<>(TurtleState.CLOSE_TO_GO_DOWN, MILLIS_CLOSE_TO_GO_DOWN));
        MY_LEVELS.add(new Pair<>(TurtleState.DOWN, MILLIS_DOWN));
        this.turtleFlagged = turtleFlagged;
    }

    /**
     * 
     */
    @Override
    public boolean isTurtleFlagged(final Obstacle obstacle) {
        return this.turtleFlagged.contains(obstacle);
    }

    /**
     * 
     */
    @Override
    public TurtleState getFlaggedTurtleState() {
        return this.turtleLevel;
    }

    /**
     * 
     */
    @Override
    public void stop() {
        this.loop = true;
    }

    /**
     * 
     */
    @Override
    public void run() {
        for (long i = 0; !this.loop; i++) {
            try {
                this.turtleLevel = MY_LEVELS.get((int) i % 3).getX();
                Thread.sleep(MY_LEVELS.get((int) i % 3).getY());
            } catch (InterruptedException e) {
            }
        }
    }

}
