package controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javafx.application.Platform;
import model.lane.LaneWithObstacles;
import model.world.World;
import utilities.Direction;
import view.View;
import view.game.ViewableEntity;

/**
 * game loop.
 */
public class GameLoop extends Thread {

    private enum State {
        READY, RUNNING, PAUSED, STOPPED
    }

    private static final Integer PLACEHOLDER = 0;

    private int fps;
    private View view;
    private volatile State state;
    private World world;
    private WorldCreatorFactory wcFactory;
    private GameDifficult diff;
    private Set<GameObserver> observers;
    private ModManagerImpl modManager;

    /**
     * @param fps 
     * @param v view
     * @param d difficult
     */
    public GameLoop(final int fps, final View v, final GameDifficult d) {
        this.fps = fps;
        view = v;
        state = State.READY;
        wcFactory = new WorldCreatorFactoryImpl();
        diff = d;
        observers = new HashSet<>();
    }
 
    /**
     * core method.
     */
    public void run() {
        modManager = new ModManagerImpl(this, 100);
        System.out.println("game loop started");
        while (!(state.equals(State.STOPPED))) {
            if (state.equals(State.PAUSED)) {
                try {
                    sleep(1 / fps);
                } catch (InterruptedException e) { }
            } else {
                long startTime = System.currentTimeMillis();
                //input handling
                //update model
                world.getLane().forEach(l -> l.update());
                List<ViewableEntity> entityToDraw = new ArrayList<>();
                for (int l = 0; l < world.getLane().size(); l++) {
                    if (world.getLane().get(l) instanceof LaneWithObstacles) {
                        final int lane = l;
                        world.getLane().get(l).getObstacle().forEach(o -> {
                            entityToDraw.add(new ViewableEntity(o.getGameObjectType(), 
                                                o.getCenter() - (o.getGameObjectType().getWidth() / 2), 
                                                        world.getLane().size() - lane,
                                                        world.getLane().get(lane).getSpeed() > 0 ? Direction.FACING_RIGHT : Direction.FACING_LEFT));
                        });
                        world.getLane().get(lane).getMods().forEach(m -> {
                            entityToDraw.add(new ViewableEntity(m.getGameObjectType(), 
                                    m.getCenter() - (m.getGameObjectType().getWidth() / 2), 
                                            world.getLane().size() - lane, Direction.FACING_LEFT));
                        });
                    }
                }
                //draw view
                Thread thr = new Thread(() -> view.draw(entityToDraw));
                thr.start();
                observers.forEach(o -> o.update(PLACEHOLDER));
                try {
                    thr.join();
                } catch (InterruptedException e1) {
                }
                long current = System.currentTimeMillis();
                try {
                    if (current - startTime < 1000 / fps) {
                        sleep((1000 / fps) - (current - startTime));
                    }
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
}
