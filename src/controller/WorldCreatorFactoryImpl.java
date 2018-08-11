package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import model.obstacle.GameObjectImpl.GameObjectType;
import model.world.World;
import model.world.WorldImpl;

/**
 * world creator.
 */
public class WorldCreatorFactoryImpl implements WorldCreatorFactory {

    private static final double MIN_SPEED = -10.0;
    private static final double MAX_SPEED = 10.0;

    private Random rand;
    private List<GameObjectType> riverObst;
    private List<GameObjectType> roadObst;
    private int fps;

    /**
     * factory constructor.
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
     * @return random double between -1 and 1
     */
    private double getRandomSpeed() {
        double speed = ThreadLocalRandom.current().nextDouble(MIN_SPEED, MAX_SPEED);
        while (speed == 0) {
            speed = ThreadLocalRandom.current().nextDouble(MIN_SPEED, MAX_SPEED);
        }
        return speed * (1d / fps);
    }
}
