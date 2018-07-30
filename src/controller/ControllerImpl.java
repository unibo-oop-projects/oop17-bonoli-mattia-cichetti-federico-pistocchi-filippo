package controller;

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
    public void startGameLoop() {

    }

    @Override
    public void stopGameLoop() {

    }

    @Override
    public void startGame() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void stopGame() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void pauseGame() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public Pair<String, Integer> getScoreList() {
        // TODO Auto-generated method stub
        return null;
    }

}
