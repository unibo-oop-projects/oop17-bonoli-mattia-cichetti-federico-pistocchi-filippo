package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import model.obstacle.ObstacleType;
import model.world.World;
import model.world.WorldImpl;

/**
 * world creator.
 */
public class WorldCreatorFactoryImpl implements WorldCreatorFactory {

    private Random rand;
    private List<ObstacleType> riverObst;
    private List<ObstacleType> roadObst;

    /**
     * factory constructor.
     */
    public WorldCreatorFactoryImpl() {
        rand = new Random();
        riverObst = new ArrayList<>();
        roadObst = new ArrayList<>();
        riverObst.addAll(Arrays.asList(ObstacleType.BIG_LOG, ObstacleType.MEDIUM_LOG, ObstacleType.SMALL_LOG, ObstacleType.TURTLE));
        roadObst.addAll(Arrays.asList(ObstacleType.PURPLE_CAR, ObstacleType.RACE_CAR, ObstacleType.TRUCK, ObstacleType.WHITE_CAR));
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
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
                .addRiverWithTurtle(getRandomSpeed(), this.getRandomInRange(2, 4))
                .addRiver(getRandomSpeed(), riverObst.get(rand.nextInt(riverObst.size())), this.getRandomInRange(2, 4))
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
        return rand.nextDouble() * (rand.nextBoolean() ? -1 : 1);
    }
}
