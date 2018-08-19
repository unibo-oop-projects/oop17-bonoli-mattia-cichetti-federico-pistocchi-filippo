package model;
 
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import controller.GameDifficult;
import controller.movement.Dispatcher;
import controller.movement.FrogCollision;
import javafx.scene.input.KeyCode;
import model.frog.Frog;
import model.gameobject.GameObject;
import model.gameobject.GameObjectImpl.GameObjectType;
import model.lane.LaneType;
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
 
    private final Set<GameObserver> observers;
    private final Set<GameObserver> advanceObservers;
    private World world;
    private Frog frog;
    private ScoreManager score;
    private GameDifficult diff;
    private WorldCreator worldCreator;
    private Dispatcher inputHandler;
    private int gameTime;
    static boolean cheatMode = false;
    /**
     *
     */
    public static void toggleCheatMode() {
        GameLogicImpl.cheatMode = !GameLogicImpl.cheatMode;
    }

    public GameLogicImpl() {
        inputHandler = new Dispatcher();
        score = new ScoreManagerImpl();
        worldCreator = new WorldCreatorImpl();
        observers = new HashSet<>();
        advanceObservers = new HashSet<>();
    }
 
    /**/
    @Override
    public void initializeGame(final int fps) {
        worldCreator.setFPS(fps);
        worldCreator.setDifficult(diff);
        world = worldCreator.createWorld();
        frog = new Frog(world, STARTING_LANE, 1.0, GameObjectType.FROG.create(STARTING_WIDTH));
        frog.setLives(STARTING_LIVES);
        gameTime = Constants.STARTING_GAME_TIME;
        score.resetScore();
    }
 
    /**/
    @Override
    public void update() {
        world.getLane().forEach(l -> l.update());
        frog.updateSpeed();
        frog.udpatePosition();
        checkCollision();
        //all den are filled, advance level
        if (world.getDen().stream().allMatch(d -> d.getGameObjectType() == GameObjectType.FILLED_DEN)) {
            System.out.println("Advance level");
            advanceLevel();
        }
    }
    /**/
    @Override
    public boolean gameOver() {
        if (frog.getLives() <= 0 || gameTime <= 0) {
            return true;
        }
        return false;
    }
 
    private void checkCollision() {                                              //Same name as FrogCollision's method, could cause confusion

        final FrogCollision collisions = new FrogCollision(frog, world);

        boolean endLaneHit = false;

        final Optional<GameObject> denHit = collisions.denReached();
        FrogCollision collision = new FrogCollision(frog, world);

        if (collision.checkCollision() && !cheatMode) {
            //remove life
            frog.setLives(frog.getLives() - 1);
            frog.moveTo(STARTING_LANE, Constants.WORLD_RIGHT_LIMIT / 2);
            System.out.println("Collision! Frog lives:" + frog.getLives()); 
            //decrease score
            score.frogDies();
            //if frog life == 0
        }
        if (denHit.isPresent()) {
            world.getDen().remove(denHit.get());
            System.out.println("Hit free den");
            //reset frog
            score.frogMovedSuccesfully(frog.getOccupiedLane());
            frog.moveTo(STARTING_LANE, Constants.WORLD_RIGHT_LIMIT / 2);
        } else { 
            if (world.getLane().get(frog.getOccupiedLane()).getLaneType() == LaneType.END_LANE  && !cheatMode) {
                frog.setLives(frog.getLives() - 1);
                frog.moveTo(STARTING_LANE, Constants.WORLD_RIGHT_LIMIT / 2);
                System.out.println("Collision! Frog lives:" + frog.getLives());
                score.frogDies();
                endLaneHit = true;
            }
        }

        if (collision.checkCollision() && !cheatMode) {
            //remove life
            frog.setLives(frog.getLives() - 1);
            frog.moveTo(STARTING_LANE, Constants.WORLD_RIGHT_LIMIT / 2);
            System.out.println("Collision! Frog lives:" + frog.getLives());
            //decrease score
            score.frogDies();
        } else if (!endLaneHit) {
            score.frogMovedSuccesfully(frog.getOccupiedLane());
        }

        final Optional<ModObstacle> mod = collision.modCollision();
        if (mod.isPresent()) {
            observers.forEach(o -> o.update(mod.get()));
        }
 
 
    }
    /**/
    @Override
    public void registerInput(final Optional<KeyCode> input) {
        if (input.isPresent()) {                                                //Check duplicated in move class, this can be made nullable but will result in more useless calls
            inputHandler.dispatch(frog, input);
        }
    }
 
    /**
    *
    */
    private void advanceLevel() {
        if (diff.equals(GameDifficult.EASY)) {
            diff = GameDifficult.NORMAL;
        } else if (diff.equals(GameDifficult.NORMAL)) {
            diff = GameDifficult.HARD;
        }
        worldCreator.setDifficult(diff);
        this.world = worldCreator.createWorld();
        System.out.println(diff);
        frog = new Frog(world, STARTING_LANE, 1.0, GameObjectType.FROG.create(STARTING_WIDTH));
        gameTime = Constants.STARTING_GAME_TIME;
        frog.setLives(STARTING_LIVES);
        advanceObservers.forEach(o -> o.update(null));
    }
    /**/
    @Override
    public void advanceTime(final int toDec) {
       gameTime -= toDec;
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
     * Default getter for the InputHandler.
     * @return InputHandler
     */
    public Dispatcher getInputHandler() {
        return inputHandler;
    }

    /**
     * Default getter for the Cheat Mode status.
     * @return boolean
     */
    public boolean isCheatMode() {
        return cheatMode;
    }

    /**************** REGISTER OBSERVERS ****************/
    /**/
    @Override
    public void registerObserver(final GameObserver g) {
        this.observers.add(g);
    }
 
    /**/
    @Override
    public void detachObservers() {
        this.observers.clear();
        this.advanceObservers.clear();
    }

    /**/
    @Override
    public void registerAdvancedObserver(final GameObserver g) {
        this.advanceObservers.add(g);
    }
}
