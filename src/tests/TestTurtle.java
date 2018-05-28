package tests;

import org.junit.Test;

import model.obstacle.ObstacleType;
import model.world.World;
import model.world.WorldImpl;

/**
 * Unit tests for Turtles.
 */
public class TestTurtle {

    /**
     * 
     */
    @Test
    public void testState() {
        final World world = new WorldImpl.Builder()
                                         .addSafeLane()
                                         .addStreet(3, ObstacleType.RACE_CAR, 2)
                                         .addStreet(3, ObstacleType.RACE_CAR, 2)
                                         .addStreet(3, ObstacleType.RACE_CAR, 2)
                                         .addStreet(3, ObstacleType.RACE_CAR, 2)
                                         .addStreet(3, ObstacleType.RACE_CAR, 2)
                                         .addSafeLane()
                                         .addRiver(3, ObstacleType.TURTLE_SET_OF_2, 2)
                                         .addRiver(3, ObstacleType.TURTLE_SET_OF_3, 2)
                                         .addRiver(3, ObstacleType.BIG_LOG, 2)
                                         .addRiver(3, ObstacleType.BIG_LOG, 2)
                                         .addRiver(3, ObstacleType.BIG_LOG, 2)
                                         .build();
    }

}
