package tests;

import static org.junit.Assert.assertEquals;


import org.junit.Test;

import model.lane.LaneType;
import model.obstacle.ObstacleType;
import model.world.World;
import model.world.WorldImpl;

/**
 * JUnit tests for world.
 */
public class TestsWorld {

    /**
     * WorldImpl tests.
     */
    @Test
    public void testWorld() {
        final World world = new WorldImpl.Builder().addSafeLane()
                                                   .addStreet(2, ObstacleType.PURPLE_CAR, 4)
                                                   .addStreet(4, ObstacleType.RACE_CAR, 2)
                                                   .addStreet(2, ObstacleType.WHITE_CAR, 3)
                                                   .addStreet(2, ObstacleType.TRUCK, 3)
                                                   .addStreet(2, ObstacleType.TRUCK, 3)
                                                   .addSafeLane()
                                                   .addRiver(3, ObstacleType.SMALL_LOG, 4)
                                                   .addRiver(2, ObstacleType.MEDIUM_LOG, 2)
                                                   .addRiver(4, ObstacleType.SMALL_LOG, 4)
                                                   .addRiver(3, ObstacleType.BIG_LOG, 1)
                                                   .addRiver(4, ObstacleType.SMALL_LOG, 4)
                                                   .build();

        assertEquals("Should be the same", world.getLane().size(), 12);
        assertEquals("Should be the same", world.getLane().get(0).getType(), LaneType.SAFE);
    }

}
