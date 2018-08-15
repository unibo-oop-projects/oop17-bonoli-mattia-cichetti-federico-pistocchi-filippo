package controller;

import java.util.List;

import model.GameLogic;
import utilities.Pair;
import view.View;

/**
 * controller implementation.
 */
public class ControllerImpl implements Controller {

    private static final int FPS_DEFAULT = 60;
    private static final GameDifficult DIFF_DEFAULT = GameDifficult.EASY;
    private static final boolean MOD_DEFAULT = true;

    private final LeaderboardManager lm;
    private View view;
    private GameLoop gameLoop;
    private int fps = FPS_DEFAULT;
    private GameDifficult diff = DIFF_DEFAULT;
    private boolean modSpawn = MOD_DEFAULT;
    private GameLogic game;

    /**
     * @param v view
     */
    public ControllerImpl(final View v, final GameLogic g) {
        view = v;
        game = g;
        lm = new LeaderboardManagerImpl();
    }
    /**
     * start the game loop.
     */
    public void startGame() {
        gameLoop = new GameLoop(fps, view, diff, game);
        gameLoop.startGameLoop();
    }
    /**
     * stop the game.
     */
    public void stopGame() {
        if (gameLoop != null && gameLoop.isRunning()) {
            gameLoop.stopGameLoop();
        }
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
    /**
     * set the FPS.
     * @param fps to be displayed
     */
    public void setFPS(final int fps) {
       this.fps = fps;
    }
    /**
     *  enable/disable mod spawning.
     *  @param spawn 
     */
    public void setModSpawing(final boolean spawn) {
        this.modSpawn = spawn;
    }

    /**
     * Getter for the GameLoop.
     * @return gameLoop
     */
    public GameLoop getGameLoop() {
        return this.gameLoop;
    }

}
