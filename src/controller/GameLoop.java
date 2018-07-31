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
                //input handling
                //update model
                world.getLane().forEach(l -> l.update());
                //draw view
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
