package controller;

import model.world.World;
import view.View;

public class GameLoop extends Thread {

    private int fps;
    private View view;
    private Controller controller;
    private GameLoopState state;
   // private World world;
    
    public GameLoop(final int fps, final Controller c, final View v) {
        this.fps = fps;
        view = v;
        controller = c;
        state = GameLoopState.READY;
    }
 
    public void run() {
        //input handling
        //update model
        //draw view
    }
    public void stopGameLoop() {
        this.state = GameLoopState.KILL;
    }
    public void pauseGameLoop() {
        state = GameLoopState.PAUSE;
    }
    public void startGameLoop() {
        state = GameLoopState.START;
        this.start();
    }
}
