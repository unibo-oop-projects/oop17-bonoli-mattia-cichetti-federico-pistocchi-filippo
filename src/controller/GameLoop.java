package controller;

import model.world.World;
import view.View;

/**
 * game loop.
 */
public class GameLoop extends Thread {

    private enum State {
        READY, RUNNING, PAUSED, STOPPED
    }

    private int fps;
    private View view;
    private Controller controller;
    private State state;
    private World world;
    private WorldCreatorFactory wcFactory;

    /**
     * @param fps 
     * @param c controller
     * @param v view
     */
    public GameLoop(final int fps, final Controller c, final View v) {
        this.fps = fps;
        view = v;
        controller = c;
        state = State.READY;
        wcFactory = new WorldCreatorFactoryImpl();
    }
 
    /**
     * core method.
     */
    public void run() {
        while (!(state.equals(State.STOPPED))) {
            if (!state.equals(State.PAUSED)) {
                try {
                    sleep(1 / fps);
                } catch (InterruptedException e) { }
            } else {
                long startTime = System.currentTimeMillis();
                //input handling
                //update model
                world.getLane().forEach(l -> l.update());
                //draw view
                long current = System.currentTimeMillis();
                try {
                    sleep((1 / fps) - (current - startTime));
                } catch (InterruptedException e) { }
            }
        }
    }
    /**
     * stop the game loop.
     */
    public void stopGameLoop() {
        this.state = State.STOPPED;
    }
    /**
     * pause the game loop.
     */
    public void pauseGameLoop() {
        state = State.PAUSED;
    }
    /**
     * start the game loop.
     */
    public void startGameLoop() {
        // todo: create world based on difficult
        state = State.RUNNING;
        this.start();
    }
    /**
     * get game loop state.
     * @return state
     */
    public State getGameLoopState() {
        return state;
    }
}
