package controller;

import java.util.Random;

import model.obstacle.ObstacleType;
import model.world.World;
import model.world.WorldImpl;

/**
 * world creator.
 */
public class WorldCreatorFactoryImpl implements WorldCreatorFactory {

    private Random rand;

    /**
     * factory constructor.
     */
    public WorldCreatorFactoryImpl() {
        rand = new Random();
    }

    /**
     * @return easy world.
     */
    public World createEasyWorld() {
        return null;
    }

    /**
     * @return normal world.
     */
    public World createNormalWorld() {
        return null;
    }
    /**
     * @return hard world.
     */
    public World createHardWorld() {
        return null;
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
