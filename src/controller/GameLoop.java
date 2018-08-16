package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import javafx.scene.input.KeyCode;
import model.lane.LaneWithObstacles;
import model.obstacle.GameObjectImpl.GameObjectType;
import utilities.Constants;
import model.GameLogic;
import utilities.Direction;
import utilities.GameObserver;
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
    private GameLogic game;
    private GameDifficult diff;
    private Set<GameObserver> observers;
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
        new ModManagerImpl(this, 100);
        System.out.println("game loop started");
        int counter = 0;
        long timePerFrame = 1000 / fps;
        while (!(state.equals(State.STOPPED))) {
            if (!state.equals(State.PAUSED)) {
                //game is active
                //input handling
                game.registerInput(view.getInput());
                //update model
                long start = System.currentTimeMillis();
                game.update();
                view.updateLives(game.getFrog().getLives());
                view.updateScore((int) game.getScoreManager().getScore());
                counter++;
                if (counter == fps) {
                    //System.out.println("Time left: " + timerSec);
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
                for (int l = 0; l < game.getWorld().getLane().size(); l++) {
                    final int lane = l;
                    if (game.getWorld().getLane().get(lane) instanceof LaneWithObstacles) {
                        game.getWorld().getLane().get(lane).getObstacle().forEach(o -> {
                            entityToDraw.add(new ViewableEntity(o.getGameObjectType(), 
                                                o.getCenter(), lane,
                                                game.getWorld().getLane().get(lane)
                                                .getSpeed() > 0 ? Direction.FACING_RIGHT : Direction.FACING_LEFT));
                        });
                    }
                    game.getWorld().getLane().get(lane).getMods().forEach(m -> {
                        entityToDraw.add(new ViewableEntity(m.getGameObjectType(),
                                m.getCenter(), lane, 
                                Direction.FACING_LEFT));
                    });
                }
                game.getWorld().getDen().forEach(d -> densToDraw.add(new ViewableEntity(
                        d.getGameObjectType(), d.getCenter(), Constants.WORLD_NUMBER_OF_LANE - 1, 
                                Direction.FACING_RIGHT)));

                entityToDraw.add(new ViewableEntity(game.getFrog().getGameObjectType(), 
                        game.getFrog().getCenter(), 
                        game.getFrog().getOccupiedLane(), game.getInputHandler().getFacing()));

                //draw view
                view.draw(entityToDraw);
                view.drawDens(densToDraw);
                view.updateTimer((double) timerSec / GAME_TIME);
                //update dens
               // view.drawDens(game.getWorld().getDen().stream().map(d -> new Pair<>(d.getCenter(), true))
                                                              //  .collect(Collectors.toList()));
                //update observers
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
                    sleep(timePerFrame);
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
     * Simple getter for the GameLogic this GameLoop is updating.
     * @return GameLogic
     */
    public GameLogic getGame() {
        return this.game;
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
