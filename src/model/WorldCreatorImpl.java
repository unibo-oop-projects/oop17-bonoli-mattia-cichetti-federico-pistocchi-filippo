package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import controller.GameDifficult;
import model.obstacle.GameObjectImpl.GameObjectType;
import model.world.World;
import model.world.WorldImpl;

/**
 * world creator.
 */
public class WorldCreatorImpl implements WorldCreator {

    private static final int MIN_SPEED = 5;
    private static final int MAX_SPEED = 15;
    private static final int MIN_OBST = 2;
    private static final int MAX_OBST = 4;
    private Random rand;
    private List<GameObjectType> riverObst;
    private List<GameObjectType> roadObst;
    private int fps;
    private GameDifficult diff = GameDifficult.EASY;

    /**
     * factory constructor.
     */
    public WorldCreatorImpl() {
        rand = new Random();
        riverObst = new ArrayList<>();
        roadObst = new ArrayList<>();
        riverObst.addAll(Arrays.asList(GameObjectType.BIG_LOG, GameObjectType.MEDIUM_LOG, GameObjectType.SMALL_LOG));
        roadObst.addAll(Arrays.asList(GameObjectType.PURPLE_CAR, GameObjectType.RACE_CAR, GameObjectType.TRUCK, GameObjectType.WHITE_CAR, GameObjectType.YELLOW_CAR));
    }

    @Override
    public World createWorld() {
        return new WorldImpl.Builder()
                .addSafeLane()
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addStreet(getRandomSpeed() * diff.getMultiplier(), roadObst.get(rand.nextInt(roadObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addStreet(getRandomSpeed() * diff.getMultiplier(), roadObst.get(rand.nextInt(roadObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addSafeLane()
                .addRiver(getRandomSpeed(),  riverObst.get(rand.nextInt(riverObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addRiverWithTurtle(getRandomSpeed(), getRandomInRange(MIN_OBST, MAX_OBST))
                .addRiver(getRandomSpeed(),  riverObst.get(rand.nextInt(riverObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addRiverWithTurtle(getRandomSpeed(), getRandomInRange(MIN_OBST, MAX_OBST))
                .addRiver(getRandomSpeed(),  riverObst.get(rand.nextInt(riverObst.size())), (int) (getRandomInRange(MIN_OBST, MAX_OBST) * diff.getMultiplier()))
                .addEndLane()
                .build();
    }

    @Override
    public void setDifficult(GameDifficult d) {
        this.diff = d;
    }

    @Override
    public void setFPS(int fps) {
        this.fps = fps;
    }
    /**
     * return a random number in range.
     * @param lower bound
     * @param upper bound
     * @return random in range
     */
    private int getRandomInRange(final int lower, final int upper) {
        return rand.nextInt(upper - lower) + lower;
    }
    /**
     * generate a random speed: the sign determines the direction of movement.
     * if the generated speed is 0, it adds the min speed value and choose a random direction (-1, 1).
     * (1d /fps) ensure synchronization with gameloop ticks;
     * @return random double
     */
    private double getRandomSpeed() {
        return ((MIN_SPEED + rand.nextInt(MAX_SPEED - MIN_SPEED + 1)) * (rand.nextBoolean() ? -1 : 1)) * (1d / fps);
    }

}
