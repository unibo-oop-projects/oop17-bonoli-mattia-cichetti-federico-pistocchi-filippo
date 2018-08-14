package controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import model.lane.LaneWithObstacles;
import model.obstacle.GameObjectImpl.GameObjectType;
import model.world.World;
import utilities.Constants;
import utilities.Direction;
import view.View;
import view.ViewImpl.GameScreen;
import view.game.ViewableEntity;

/**
 * game loop.
 */
public class GameLoop extends Thread {

    private enum State {
        READY, RUNNING, PAUSED, STOPPED
    }

    private static final Integer PLACEHOLDER = 0;
    private static final int GAME_TIME = 40;

    private int fps;
    private View view;
    private volatile State state;
    private World world;
    private WorldCreatorFactory wcFactory;
    private GameDifficult diff;
    private Set<GameObserver> observers;
    private ModManagerImpl modManager;
    private int timerSec;

    /**
     * @param fps 
     * @param v view
     * @param d difficult
     */
    public GameLoop(final int fps, final View v, final GameDifficult d) {
        this.fps = fps;
        view = v;
        state = State.READY;
        wcFactory = new WorldCreatorFactoryImpl(fps);
        diff = d;
        observers = new HashSet<>();
    }
 
    /**
     * core method.
     */
    public void run() {

        timerSec = GAME_TIME;
        modManager = new ModManagerImpl(this, 100);
        System.out.println("game loop started");
        int counter = 0;
        long timePerFrame = 1000 / fps;
        while (!(state.equals(State.STOPPED))) {
            if (!state.equals(State.PAUSED)) {
                //game is active
                //input handling
                //update model
                long start = System.currentTimeMillis();
                world.getLane().forEach(l -> l.update());
                counter++;
                if (counter == fps) {
                    System.out.println("Time left: " + timerSec);
                    timerSec--;
                    counter = 0;
                    if (timerSec == 0) {
                        view.changeScene(GameScreen.ENDMENU);
                        this.stopGameLoop();
                    }
                }
                //drawing
                List<ViewableEntity> entityToDraw = new ArrayList<>();
                List<ViewableEntity> densToDraw = new ArrayList<>();
                for (int l = 0; l < world.getLane().size(); l++) {
                    final int lane = l;
                    if (world.getLane().get(lane) instanceof LaneWithObstacles) {
                        world.getLane().get(lane).getObstacle().forEach(o -> {
                            entityToDraw.add(new ViewableEntity(o.getGameObjectType(), 
                                                o.getCenter(), lane,
                                                world.getLane().get(lane)
                                                                .getSpeed() > 0 
                                                                ? Direction.FACING_RIGHT 
                                                                : Direction.FACING_LEFT));
                        });
                    }
                    world.getLane().get(lane).getMods().forEach(m -> {
                        entityToDraw.add(new ViewableEntity(m.getGameObjectType(), 
                                m.getCenter(), lane, 
                                Direction.FACING_RIGHT));
                    });
                }
                world.getDen().forEach(d -> densToDraw.add(new ViewableEntity(
                        d.getGameObjectType(), d.getCenter(), Constants.WORLD_NUMBER_OF_LANE - 1, 
                                Direction.FACING_RIGHT)));
                entityToDraw.add(new ViewableEntity(GameObjectType.FROG, 
                        (Constants.WORLD_RIGHT_LIMIT - Constants.WORLD_LEFT_LIMIT) / 2, 
                        0, Direction.FACING_UP));

                //draw view
                view.draw(entityToDraw);
                view.drawDens(densToDraw);
                view.updateTimer((double) timerSec / GAME_TIME);
                observers.forEach(o -> o.update(PLACEHOLDER));
                //keeping up
                long current = System.currentTimeMillis();
                try {
                    if (current - start < timePerFrame) {
                        sleep(timePerFrame - (current - start));
                    }
                } catch (InterruptedException e) { }
            } else {
                //game is paused
                try {
                    sleep(1);
                } catch (InterruptedException e) { }
            }
        }
    }
    /**
     * stop the game loop.
     */
    public synchronized void stopGameLoop() {
        this.state = State.STOPPED;
    }
    /**
     * pause the game loop.
     */
    public synchronized void pauseGameLoop() {
        state = State.PAUSED;
    }
    /**
     * start the game loop.
     */
    public synchronized void startGameLoop() {
        // todo: create world based on difficult
        switch (diff) {
        case EASY: world = wcFactory.createEasyWorld(); break;
        case NORMAL: world = wcFactory.createNormalWorld(); break;
        case HARD: world = wcFactory.createHardWorld(); break;
        default:
            break;
        }
        state = State.RUNNING;
        this.start();
    }
    /**
     * resume game loop.
     */
    public synchronized void resumeGameLoop() {
        state = State.RUNNING;
    }
    /**
     * Simple getter for the World.
     * @return the world this GameLoop is updating
     */
    public World getWorld() {
        return world;
    }

    /**
     * Registers a GameObserver to the list of observers that is updated once per tick.
     * @param o The GameObserver to register.
     */
    public void registerObserver(final GameObserver o) {
        this.observers.add(o);
    }
    /**
     * getter for current gameloop status.
     * @return state of the gameloop
     */
    public boolean isActive() {
        return state.equals(State.RUNNING) || state.equals(State.PAUSED) ? true : false;
    }
}
