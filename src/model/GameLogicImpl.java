package model;

import java.util.Optional;

import controller.GameDifficult;
import controller.movement.FrogCollision;
import controller.movement.Move;
import javafx.scene.input.KeyCode;
import model.frog.Frog;
import model.mod.ModType;
import model.obstacle.GameObject;
import model.obstacle.GameObjectImpl.GameObjectType;
import model.score.ScoreManager;
import model.score.ScoreManagerImpl;
import model.world.World;
/**
 *
 */
public class GameLogicImpl implements GameLogic {
    private static final int STARTING_LANE = 12;
    private static final int STARTING_LIVES = 3;
    
    private World world;
    private Frog frog;
    private ScoreManager score;
    private GameDifficult diff;
    private WorldCreator worldCreator;
    private Move inputHandler;

    /**
     * 
     */
    public GameLogicImpl() {
        inputHandler = new Move();
        score = new ScoreManagerImpl();
        worldCreator = new WorldCreatorImpl();
    }

    /**/
    @Override
    public void initializeGame(final int fps) {
        worldCreator.setFPS(fps);
        worldCreator.setDifficult(diff);
        world = worldCreator.createWorld();
        frog = new Frog(world, STARTING_LANE, 1.0, GameObjectType.FROG.create(0.0));
        frog.setLives(STARTING_LIVES);
    }

    /**/
    @Override
    public void update() {
        world.getLane().forEach(l -> l.update());
        score.frogMovedSuccesfully(frog.getOccupiedLane());
    }

    @Override
    public void checkCollision() {                                              //Same name as FrogCollision's method, could cause confusion
        FrogCollision collisions = new FrogCollision(frog, world);
        if (collisions.checkCollision()) {
                //remove life
                frog.setLives(frog.getLives()-1);                               //Lives needs to be set prior to this point, maybe based on difficulty ? For now used a constant
                //decrease score
                
                //if frog life == 0
                if(frog.getLives() == 0) {
                //end game
                }    
        }
        if (collisions.denReached()) {
                //reset frog
                frog.moveTo(STARTING_LANE, 0.0);
                //add score
        }
        ModType modHit = collisions.modCollision();
        if (modHit != null) {
                //execute mod
        }
    }

    @Override
    public void registerInput(final Optional<KeyCode> input) {
        if (input.isPresent()) {                                                //Check duplicated in move class, this can be made nullable but will result in more useless calls
            inputHandler.execute(frog, input);
        }
    }

    /**/
    @Override
    public void advanceLevel() {
        if (diff.equals(GameDifficult.EASY)) {
            worldCreator.setDifficult(GameDifficult.NORMAL);
        } else if (diff.equals(GameDifficult.NORMAL)) {
            worldCreator.setDifficult(GameDifficult.HARD);
        }
        this.world = worldCreator.createWorld();
    }

    /**/
    @Override
    public void setDifficult(final GameDifficult d) {
        this.diff = d;
        score.setDifficult(diff);
    }

    /********************* GENERAL PURPOSE GETTERS ************************/

    /**
     * Default getter for the World.
     * @return world
     */
    public World getWorld() {
        return world;
    }

    /**
     * Default getter for the Frog.
     * @return frog
     */
    public Frog getFrog() {
        return frog;
    }

    /**
     * Default getter for the ScoreManager.
     * @return scoreManager
     */
    public ScoreManager getScoreManager() {
        return score;
    }

    /**
     * Default getter for the difficulty.
     * @return difficult
     */
    public GameDifficult getDifficult() {
        return diff;
    }

    /**
     * Default getter for the WorldCreator.
     * @return worldCreator
     */
    public WorldCreator getWorldCreator() {
        return worldCreator;
    }
}
