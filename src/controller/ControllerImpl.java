package controller;

import java.util.List;
import model.world.World;
import utilities.Pair;
import view.View;
import view.ViewImpl;

/**
 * controller implementation.
 */
public class ControllerImpl implements Controller {

    private final int FPS_DEFAULT = 60;
    private final GameDifficult DIFF_DEFAULT = GameDifficult.EASY;
    private final boolean MOD_DEFAULT = true;

    private LeaderboardManager lm;
    private View view;
    private GameLoop gameLoop;
    private int fps = FPS_DEFAULT;
    private GameDifficult diff = DIFF_DEFAULT;
    private boolean modSpawn = MOD_DEFAULT;

    /**
     * @param v view
     * @param fps to be displayed
     */
    public ControllerImpl(final View v, final int fps) {
        view = v;
        lm = new LeaderboardManagerImpl();
    }
    /**
     * start the game loop.
     */
    public void startGame() {
        if (gameLoop == null) {
            gameLoop = new GameLoop(fps, view, diff);
        }
        gameLoop.startGameLoop();
    }
    /**
     * stop the game.
     */
    public void stopGame() {
        gameLoop.stopGameLoop();
    }
    /**
     * pause the game.
     */
    public void pauseGame() {
        gameLoop.pauseGameLoop();
    }
    /**
     * resume the game from pause.
     */
    public void resumeGame() {
        gameLoop.resumeGameLoop();
    }
    /**
     * retrieve the score.
     * @return score list
     */
    public List<Pair<String, Integer>> getScoreList() {
        return lm.getScoreList();
    }
    /**
     * set the difficult.
     * @param d difficult
     */
    public void setDifficult(final GameDifficult d) {
        diff = d;
    }
    @Override
    public void setFPS(int fps) {
       this.fps = fps;
    }
    @Override
    public void setModSpawing(boolean spawn) {
        this.modSpawn = spawn;
    }

}
