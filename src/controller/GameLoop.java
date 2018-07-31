package controller;

import model.world.World;
import view.View;

public class GameLoop extends Thread {

    private enum State{
        READY, RUNNING, PAUSED, STOPPED
    }

    private int fps;
    private View view;
    private Controller controller;
    private State state;
   // private World world;

    public GameLoop(final int fps, final Controller c, final View v) {
        this.fps = fps;
        view = v;
        controller = c;
        state = State.READY;
    }
 
    public void run() {
        //input handling
        //update model
        //draw view
    }
    public void stopGameLoop() {
        this.state = State.STOPPED;
    }
    public void pauseGameLoop() {
        state = State.PAUSED;
    }
    public void startGameLoop() {
        state = State.RUNNING;
        this.start();
    }
    public State getGameLoopState() {
        return state;
    }
}
