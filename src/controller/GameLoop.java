package controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import model.GameLogic;
import model.lane.LaneWithObstacles;
import model.world.World;
import utilities.Direction;
import utilities.Pair;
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
    private static final int GAME_TIME = 5;

    private int fps;
    private View view;
    private volatile State state;
    private GameLogic game;
    private GameDifficult diff;
    private Set<GameObserver> observers;
    private ModManagerImpl modManager;
    private int timerSec;

    /**
     * @param fps 
     * @param v view
     * @param d difficult
     * @param g gamelogic
     */
    public GameLoop(final int fps, final View v, final GameDifficult d, final GameLogic g) {
        this.fps = fps;
        view = v;
        state = State.READY;
        game = g;
        diff = d;
        game.setDifficult(diff);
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
        while (!(state.equals(State.STOPPED))) {
            if (state.equals(State.PAUSED)) {
                try {
                    sleep(1000 / fps);
                } catch (InterruptedException e) { }
            } else {
                long start = System.currentTimeMillis();
                //input handling
                //update model
                game.update();
                counter++;
                List<ViewableEntity> entityToDraw = new ArrayList<>();
                for (int l = 0; l < game.getWorld().getLane().size(); l++) {
                    final int lane = l;
                    if (game.getWorld().getLane().get(lane) instanceof LaneWithObstacles) {
                        game.getWorld().getLane().get(lane).getObstacle().forEach(o -> {
                            entityToDraw.add(new ViewableEntity(o.getGameObjectType(), 
                                                o.getCenter(), game.getWorld().getLane().size() - lane,
                                                game.getWorld().getLane().get(lane)
                                                                .getSpeed() > 0 
                                                                ? Direction.FACING_RIGHT 
                                                                : Direction.FACING_LEFT));
                        });
                    }
                    game.getWorld().getLane().get(lane).getMods().forEach(m -> {
                        entityToDraw.add(new ViewableEntity(m.getGameObjectType(), 
                                m.getCenter(), game.getWorld().getLane().size() - lane, 
                                Direction.FACING_LEFT));
                    });
                }
                if (counter == fps) {
                    System.out.println("Time left: " + timerSec);
                    timerSec--;
                    view.updateTimer((double) timerSec / GAME_TIME);
                    counter = 0;
                    if (timerSec == 0) {
                        view.changeScene(GameScreen.ENDMENU);
                        this.stopGameLoop();
                    }
                }
                //draw view
                view.draw(entityToDraw);
                //update dens
                view.drawDens(game.getWorld().getDen().stream().map(d -> new Pair<>(d.getCenter(), true))
                                                                .collect(Collectors.toList()));
                //update observers
                observers.forEach(o -> o.update(PLACEHOLDER));

                long current = System.currentTimeMillis();
                try {
                    if (current - start < 1000 / fps) {
                        sleep((1000 / fps) - (current - start));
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
        // todo: gameloop should not contain world anymore
        game.initializeGame(fps);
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
        return game.getWorld();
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
    public boolean isRunning() {
        return state.equals(State.RUNNING) || state.equals(State.PAUSED) ? true : false;
    }
}
