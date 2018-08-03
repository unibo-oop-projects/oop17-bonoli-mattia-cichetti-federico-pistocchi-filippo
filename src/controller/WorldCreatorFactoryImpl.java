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
    private List<ObstacleType> logs;
    private List<ObstacleType> cars;

    /**
     * factory constructor.
     */
    public WorldCreatorFactoryImpl() {
        rand = new Random();
        logs = new ArrayList<>();
        cars = new ArrayList<>();
        logs.addAll(Arrays.asList(ObstacleType.BIG_LOG, ObstacleType.MEDIUM_LOG, ObstacleType.SMALL_LOG));
        cars.addAll(Arrays.asList(ObstacleType.PURPLE_CAR, ObstacleType.RACE_CAR, ObstacleType.TRUCK, ObstacleType.WHITE_CAR));
    }

    /**
     * @return easy world.
     */
    public World createEasyWorld() {
        return new WorldImpl.Builder()
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addSafeLane()
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .build();
    }

    /**
     * @return normal world.
     */
    public World createNormalWorld() {
        return new WorldImpl.Builder()
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addSafeLane()
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .build();
    }
    /**
     * @return hard world.
     */
    public World createHardWorld() {
        return new WorldImpl.Builder()
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addStreet(0, cars.get(rand.nextInt(cars.size())), this.getRandomInRange(2, 4))
                .addSafeLane()
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
                .addRiver(0, logs.get(rand.nextInt(logs.size())), this.getRandomInRange(2, 4))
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
}
