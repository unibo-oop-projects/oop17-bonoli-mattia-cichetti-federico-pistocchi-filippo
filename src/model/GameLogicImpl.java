package model;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import controller.GameDifficult;
import controller.movement.FrogCollision;
import controller.movement.Move;
import javafx.scene.input.KeyCode;
import model.frog.Frog;
import model.gameobject.GameObjectImpl.GameObjectType;
import model.mod.ModObstacle;
import model.score.ScoreManager;
import model.score.ScoreManagerImpl;
import model.world.World;
import utilities.Constants;
import utilities.GameObserver;
/**
 *
 */
public class GameLogicImpl implements GameLogic {
    private static final int STARTING_LANE = 0;
    private static final int STARTING_LIVES = 3;
    /**
     * starting width, default is half lane.
     */
    public static final double STARTING_WIDTH = 50.0;
    /**
     * starting time.
     */
    public static final int STARTING_GAME_TIME = 120;

    private final Set<GameObserver> observers;
    private World world;
    private Frog frog;
    private ScoreManager score;
    private GameDifficult diff;
    private WorldCreator worldCreator;
    private Move inputHandler;
    private int gameTime;
    /**
     * 
     */
    public GameLogicImpl() {
        inputHandler = new Move();
        score = new ScoreManagerImpl();
        worldCreator = new WorldCreatorImpl();
        observers = new HashSet<>();
    }

    /**/
    @Override
    public void initializeGame(final int fps) {
        worldCreator.setFPS(fps);
        worldCreator.setDifficult(diff);
        world = worldCreator.createWorld();
        frog = new Frog(world, STARTING_LANE, 1.0, GameObjectType.FROG.create(STARTING_WIDTH));
        frog.setLives(STARTING_LIVES);
        gameTime = STARTING_GAME_TIME;
    }

    /**/
    @Override
    public void update() {
        world.getLane().forEach(l -> l.update());
        score.frogMovedSuccesfully(frog.getOccupiedLane());
        frog.updateSpeed();
        frog.udpatePosition();
        checkCollision();
    }
    /**/
    @Override
    public boolean gameOver() {
        if (frog.getLives() == 0 || gameTime == 0) {
            return true;
        }
        return false;
    }

    private void checkCollision() {                                              //Same name as FrogCollision's method, could cause confusion
        FrogCollision collisions = new FrogCollision(frog, world);
        if (collisions.checkCollision()) {
            //remove life
            frog.setLives(frog.getLives() - 1);
            frog.moveTo(STARTING_LANE, Constants.WORLD_RIGHT_LIMIT / 2);
            System.out.println("Collision! Frog lives:" + frog.getLives()); 
            //decrease score
            score.frogDies();
            //if frog life == 0
        }
        if (collisions.denReached()) {
            //reset frog
            frog.moveTo(STARTING_LANE, Constants.WORLD_RIGHT_LIMIT / 2);
            //add score
        }
        Optional<ModObstacle> mod = collisions.modCollision();
        if (mod.isPresent()) {
            observers.forEach(o -> o.update(mod.get()));
        }
    }
    /**/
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
        gameTime = STARTING_GAME_TIME;
    }
    /**/
    @Override
    public void advanceTime() {
       gameTime--;
    }
    /**/
    @Override
    public int getTime() {
        return gameTime;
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

    /**
     * Default getter for the InputHandler.
     * @return InputHandler
     */
    public Move getInputHandler() {
        return inputHandler;
    }

    /**************** REGISTER OBSERVERS ****************/
    /**/
    @Override
    public void registerObserver(final GameObserver g) {
        this.observers.add(g);
    }
}
