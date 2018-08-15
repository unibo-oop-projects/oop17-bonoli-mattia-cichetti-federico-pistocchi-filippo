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
    private static final boolean RES_DEFAULT = false;

    private final LeaderboardManager lm;
    private View view;
    private GameLoop gameLoop;
    private int fps = FPS_DEFAULT;
    private GameDifficult diff = DIFF_DEFAULT;
    private boolean resizable = RES_DEFAULT;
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

    /**/
    @Override
    public void setResizableView(final boolean res) {
        this.resizable = res;
    }

    /**/
    @Override
    public boolean isResizableView() {
        return this.resizable;
    }

    /**/
    @Override
    public GameLogic getGameLogic() {
        return this.game;
    }
}
