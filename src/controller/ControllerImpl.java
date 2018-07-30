package controller;

import java.util.List;
import java.util.Optional;

import model.world.World;
import utilities.Pair;
import view.View;

/**
 * controller implementation.
 */
public class ControllerImpl implements Controller {

    private LeaderboardManager lm;
    private View view;
    private GameLoop gameLoop;
    private int fps;
    private World world;

    public ControllerImpl(final View v, final int fps) {
        view = v;
        lm = new LeaderboardManagerImpl();
        //JUST PLACEHOLDER FOR NOW
        gameLoop = new GameLoop(fps, this, view);
    }
    public void startGame() {
        gameLoop.startGameLoop();
    }
    public void stopGame() {
        gameLoop.stopGameLoop();
    }
    public void pauseGame() {
        gameLoop.pauseGameLoop();
    }
    public List<Pair<String, Integer>> getScoreList() {
        return lm.getScoreList();
    }

}
