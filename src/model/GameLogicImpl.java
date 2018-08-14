package model;

import controller.GameDifficult;
import model.frog.Frog;
import model.score.ScoreManager;
import model.world.World;

/**
 *
 */
public class GameLogicImpl implements GameLogic {
    private World world;
    private Frog frog;
    private ScoreManager score;
    private GameDifficult diff;
    private WorldCreator worldCreator;
 
    public GameLogicImpl() {
        worldCreator = new WorldCreatorImpl();
        worldCreator.setFPS(60);
    }

    @Override
    public void update() {
       
    }

    @Override
    public void checkCollision() {

    }

    @Override
    public void registerInput() {

    }

    @Override
    public void advanceLevel() {
        if (diff.equals(GameDifficult.EASY)) {
            worldCreator.setDifficult(GameDifficult.NORMAL);
        } else if (diff.equals(GameDifficult.NORMAL)) {
            worldCreator.setDifficult(GameDifficult.HARD);
        }
        this.world = worldCreator.createWorld();
    }

    @Override
    public void setDifficult(GameDifficult d) {
        this.diff = d;
    }

}
