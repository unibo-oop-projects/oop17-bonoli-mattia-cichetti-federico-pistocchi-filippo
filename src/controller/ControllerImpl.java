package controller;

import java.util.List;

import utilities.Pair;
import view.View;

/**
 * controller implementation.
 */
public class ControllerImpl implements Controller {

    private LeaderboardManager lm;
    private View view;
    private GameLoop gameLoop;

    public ControllerImpl(final View v) {
        view = v;
        lm = new LeaderboardManagerImpl();
        gameLoop = new GameLoop();
    }

    @Override
    public void startGame() {
    }

    @Override
    public void stopGame() {

    }

    @Override
    public void pauseGame() {
    }

    public List<Pair<String, Integer>> getScoreList() {
        return lm.getScoreList();
    }

}
