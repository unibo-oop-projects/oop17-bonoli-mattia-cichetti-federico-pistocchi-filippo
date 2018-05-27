package model.turtle;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import model.obstacle.Obstacle;

/**
 *
 */
public class TurtleManagerImpl implements TurtleManager {

    private static final List<Pair<TurtleState, Integer>> MY_LEVELS = new LinkedList<>();
    private static final int MILLS_UP = 4000;
    private static final int MILLS_CLOSE_TO_GO_DOWN = 2000;
    private static final int MILLS_DOWN = 2000;

    private boolean loop;
    private final Set<Obstacle> turtleSet;
    private TurtleState turtleLevel;

    /**
     * 
     * @param turtleSet the flag set.
     */
    public TurtleManagerImpl(final Set<Obstacle> turtleSet) {
        MY_LEVELS.add(new Pair<TurtleState, Integer>(TurtleState.UP, MILLS_UP));
        MY_LEVELS.add(new Pair<TurtleState, Integer>(TurtleState.CLOSE_TO_GO_DOWN, MILLS_CLOSE_TO_GO_DOWN));
        MY_LEVELS.add(new Pair<TurtleState, Integer>(TurtleState.DOWN, MILLS_DOWN));

        this.turtleLevel = TurtleState.UP;
        this.turtleSet = turtleSet;
    }

    /**
     * 
     */
    @Override
    public TurtleState getTurtleState(final Obstacle obstacle) {
        return this.turtleSet.contains(obstacle) ? this.turtleLevel : TurtleState.UP;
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
        for (int i = 0; !this.loop; i++) {
            try {
                Thread.sleep(MY_LEVELS.get(i % 3).getY());
                this.turtleLevel = MY_LEVELS.get(i % 3).getX();
            } catch (InterruptedException e) {

            }
        }
    }

}
