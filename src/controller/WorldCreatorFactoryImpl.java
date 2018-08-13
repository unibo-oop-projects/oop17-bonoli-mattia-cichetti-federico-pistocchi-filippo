package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import model.obstacle.GameObjectImpl.GameObjectType;
import model.world.World;
import model.world.WorldImpl;

/**
 * world creator.
 */
public class WorldCreatorFactoryImpl implements WorldCreatorFactory {

    private static final int LEFT_SPEED = -10;
    private static final int RIGHT_SPEED = 10;
    private static final int MIN_SPEED = 5;

    private Random rand;
    private List<GameObjectType> riverObst;
    private List<GameObjectType> roadObst;
    private int fps;

    /**
     * factory constructor.
     * @param fps from controller
     */
    public WorldCreatorFactoryImpl(final int fps) {
        this.fps = fps;
        rand = new Random();
        riverObst = new ArrayList<>();
        roadObst = new ArrayList<>();
        riverObst.addAll(Arrays.asList(GameObjectType.BIG_LOG, GameObjectType.MEDIUM_LOG, GameObjectType.SMALL_LOG));
        roadObst.addAll(Arrays.asList(GameObjectType.PURPLE_CAR, GameObjectType.RACE_CAR, GameObjectType.TRUCK, GameObjectType.WHITE_CAR));
    }

    /**
     * @return easy world.
     */
    public World createEasyWorld() {
        return new WorldImpl.Builder()
                .addSafeLane()
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addSafeLane()
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 3))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 3))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 3))
                .addEndLane()
                .build();
    }

    /**
     * @return normal world.
     */
    public World createNormalWorld() {
        return new WorldImpl.Builder()
                .addSafeLane()
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addSafeLane()
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addEndLane()
                .build();
    }
    /**
     * @return hard world.
     */
    public World createHardWorld() {
        return new WorldImpl.Builder()
                .addSafeLane()
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addStreet(getRandomSpeed(), roadObst.get(rand.nextInt(roadObst.size())), this.getRandomInRange(2, 4))
                .addSafeLane()
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addEndLane()
                .build();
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
        double speed = (rand.nextInt(Math.abs(LEFT_SPEED) + RIGHT_SPEED + 1) - RIGHT_SPEED);
        return (speed == 0 ? speed + MIN_SPEED * (rand.nextBoolean() ? -1 : 1) : speed) * (1d / fps);
    }
}
